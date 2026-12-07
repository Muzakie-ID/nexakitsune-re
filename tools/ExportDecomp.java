// Dump every function's decompilation plus symbols and strings.
//
//   analyzeHeadless <proj> <name> -import lib.so \
//       -scriptPath tools -postScript ExportDecomp.java <outdir>
//
// <outdir>/<lib>.c          "/* <addr> <name> */" + body, address order
// <outdir>/<lib>.symbols.txt
// <outdir>/<lib>.strings.txt
//
// Output is UTF-8 with LF line ends on every host.
//@category Export

import java.io.File;
import java.io.PrintWriter;

import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.listing.Data;
import ghidra.program.model.listing.Function;
import ghidra.program.model.symbol.Symbol;
import ghidra.program.model.symbol.SymbolTable;

public class ExportDecomp extends GhidraScript {

    private static void ln(PrintWriter w, String s) {
        w.print(s);
        w.print('\n');
    }

    @Override
    protected void run() throws Exception {
        File dir = new File(getScriptArgs()[0]);
        dir.mkdirs();
        String lib = currentProgram.getName().replaceFirst("\\.so$", "");

        DecompInterface ifc = new DecompInterface();
        ifc.openProgram(currentProgram);
        int ok = 0, bad = 0;
        try (PrintWriter w = new PrintWriter(new File(dir, lib + ".c"), "UTF-8")) {
            for (Function f : currentProgram.getFunctionManager().getFunctions(true)) {
                if (monitor.isCancelled())
                    break;
                if (f.isExternal() || f.isThunk())
                    continue;
                ln(w, "");
                ln(w, "/* " + f.getEntryPoint() + " " + f.getName(true) + " */");
                DecompileResults r = ifc.decompileFunction(f, 120, monitor);
                if (r.decompileCompleted()) {
                    ln(w, r.getDecompiledFunction().getC().replace("\r\n", "\n"));
                    ok++;
                } else {
                    ln(w, "/* failed: " + r.getErrorMessage() + " */");
                    bad++;
                }
            }
        } finally {
            ifc.dispose();
        }

        SymbolTable st = currentProgram.getSymbolTable();
        try (PrintWriter w = new PrintWriter(new File(dir, lib + ".symbols.txt"), "UTF-8")) {
            ln(w, "# exports");
            for (Symbol s : st.getAllSymbols(true))
                if (s.isExternalEntryPoint())
                    ln(w, s.getAddress() + " " + s.getName(true));
            ln(w, "# imports");
            for (Symbol s : st.getExternalSymbols())
                ln(w, s.getName(true));
        }

        // one string per line, so embedded newlines are shown as "\n"
        try (PrintWriter w = new PrintWriter(new File(dir, lib + ".strings.txt"), "UTF-8")) {
            for (Data d : currentProgram.getListing().getDefinedData(true)) {
                Object v = d.hasStringValue() ? d.getValue() : null;
                if (v != null && v.toString().length() >= 4)
                    ln(w, d.getAddress() + " " + v.toString().replace("\n", "\\n"));
            }
        }

        println(lib + ": " + ok + " decompiled, " + bad + " failed");
    }
}
