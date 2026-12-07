package top.niunaijun.blackbox.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShellUtils {
    public static final String COMMAND_EXIT = "exit\n";
    public static final String COMMAND_LINE_END = "\n";
    public static final String COMMAND_SH = "sh";
    public static final String COMMAND_SU = "su";

    public static class CommandResult {
        public int result;
        public String successMsg;

        public CommandResult(int i4) {
            this.result = i4;
        }

        public CommandResult(int i4, String str) {
            this.result = i4;
            this.successMsg = str;
        }
    }

    private ShellUtils() {
        throw new AssertionError();
    }

    public static boolean checkRootPermission() {
        return execCommand("echo root", true, false).result == 0;
    }

    public static CommandResult execCommand(String str, boolean z3) {
        return execCommand(new String[]{str}, z3, true);
    }

    public static CommandResult execCommand(List<String> list, boolean z3) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z3, true);
    }

    public static CommandResult execCommand(String[] strArr, boolean z3) {
        return execCommand(strArr, z3, true);
    }

    public static CommandResult execCommand(String str, boolean z3, boolean z4) {
        return execCommand(new String[]{str}, z3, z4);
    }

    public static CommandResult execCommand(List<String> list, boolean z3, boolean z4) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z3, z4);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0138 A[Catch: IOException -> 0x0134, TRY_LEAVE, TryCatch #3 {IOException -> 0x0134, blocks: (B:103:0x0130, B:107:0x0138), top: B:120:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0141  */
    /* JADX WARN: Code duplicated, block: B:118:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd A[Catch: IOException -> 0x00d1, TRY_LEAVE, TryCatch #4 {IOException -> 0x00d1, blocks: (B:58:0x00c8, B:60:0x00cd), top: B:122:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6 A[Catch: IOException -> 0x00f2, TRY_LEAVE, TryCatch #5 {IOException -> 0x00f2, blocks: (B:73:0x00ee, B:77:0x00f6), top: B:124:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff A[PHI: r2 r3 r9 r10
  0x00ff: PHI (r2v4 ??) = (r2v3 ??), (r2v6 ??) binds: [B:80:0x00fd, B:94:0x011e] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r3v6 java.io.DataOutputStream) = (r3v5 java.io.DataOutputStream), (r3v8 java.io.DataOutputStream) binds: [B:80:0x00fd, B:94:0x011e] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r9v9 java.lang.StringBuilder) = (r9v8 java.lang.StringBuilder), (r9v11 java.lang.StringBuilder) binds: [B:80:0x00fd, B:94:0x011e] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r10v11 ??) = (r10v10 ??), (r10v13 ??) binds: [B:80:0x00fd, B:94:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0117 A[Catch: IOException -> 0x0113, TRY_LEAVE, TryCatch #2 {IOException -> 0x0113, blocks: (B:87:0x010f, B:91:0x0117), top: B:118:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static CommandResult execCommand(String[] strArr, boolean z3, boolean z4) throws Throwable {
        ?? r9;
        ?? r10;
        StringBuilder sb;
        Process process;
        DataOutputStream dataOutputStream;
        Process process2;
        ?? r3;
        ?? r4;
        ?? r5;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        BufferedReader bufferedReader4;
        DataOutputStream dataOutputStream2 = null;
        dataOutputStream2 = null;
        ?? WaitFor = -1;
        WaitFor = -1;
        WaitFor = -1;
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    try {
                        Process processExec = Runtime.getRuntime().exec(z3 ? COMMAND_SU : COMMAND_SH);
                        try {
                            dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                            try {
                                try {
                                    for (String str : strArr) {
                                        if (str != null) {
                                            dataOutputStream.write(str.getBytes());
                                            dataOutputStream.writeBytes(COMMAND_LINE_END);
                                            dataOutputStream.flush();
                                        }
                                    }
                                    dataOutputStream.writeBytes(COMMAND_EXIT);
                                    dataOutputStream.flush();
                                    WaitFor = processExec.waitFor();
                                    try {
                                        if (z4 != 0) {
                                            sb = new StringBuilder();
                                            try {
                                                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                                                while (true) {
                                                    try {
                                                        String line = bufferedReader.readLine();
                                                        bufferedReader2 = bufferedReader;
                                                        if (line == null) {
                                                            break;
                                                        }
                                                        sb.append(line + COMMAND_LINE_END);
                                                    } catch (IOException e4) {
                                                        e = e4;
                                                        bufferedReader4 = bufferedReader;
                                                        z4 = processExec;
                                                        r5 = bufferedReader4;
                                                        r3 = WaitFor;
                                                        e.printStackTrace();
                                                        if (dataOutputStream != null) {
                                                            try {
                                                                dataOutputStream.close();
                                                                if (r5 != 0) {
                                                                    r5.close();
                                                                }
                                                            } catch (IOException e5) {
                                                                e5.printStackTrace();
                                                                if (z4 != 0) {
                                                                    z4.destroy();
                                                                }
                                                                sb = sb;
                                                                WaitFor = r3;
                                                                return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                                                            }
                                                        } else if (r5 != 0) {
                                                            r5.close();
                                                        }
                                                        if (z4 != 0) {
                                                            z4.destroy();
                                                        }
                                                        sb = sb;
                                                        WaitFor = r3;
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        bufferedReader3 = bufferedReader;
                                                        z4 = processExec;
                                                        r4 = bufferedReader3;
                                                        r3 = WaitFor;
                                                        e.printStackTrace();
                                                        if (dataOutputStream != null) {
                                                            try {
                                                                dataOutputStream.close();
                                                                if (r4 != 0) {
                                                                    r4.close();
                                                                }
                                                            } catch (IOException e7) {
                                                                e7.printStackTrace();
                                                                if (z4 != 0) {
                                                                    z4.destroy();
                                                                }
                                                                sb = sb;
                                                                WaitFor = r3;
                                                                return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                                                            }
                                                        } else if (r4 != 0) {
                                                            r4.close();
                                                        }
                                                        if (z4 != 0) {
                                                            z4.destroy();
                                                        }
                                                        sb = sb;
                                                        WaitFor = r3;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        dataOutputStream2 = dataOutputStream;
                                                        r9 = processExec;
                                                        r10 = bufferedReader;
                                                        if (dataOutputStream2 != null) {
                                                            try {
                                                                dataOutputStream2.close();
                                                                if (r10 != 0) {
                                                                    r10.close();
                                                                }
                                                            } catch (IOException e8) {
                                                                e8.printStackTrace();
                                                                if (r9 != 0) {
                                                                    r9.destroy();
                                                                    throw th;
                                                                }
                                                                throw th;
                                                            }
                                                        } else if (r10 != 0) {
                                                            r10.close();
                                                        }
                                                        if (r9 != 0) {
                                                            r9.destroy();
                                                            throw th;
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                dataOutputStream.close();
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                                processExec.destroy();
                                            } catch (IOException e9) {
                                                bufferedReader4 = null;
                                                e = e9;
                                            } catch (Exception e10) {
                                                bufferedReader3 = null;
                                                e = e10;
                                            }
                                            return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                                        }
                                        sb = null;
                                        bufferedReader2 = null;
                                        dataOutputStream.close();
                                        if (bufferedReader2 != null) {
                                            bufferedReader2.close();
                                        }
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                    processExec.destroy();
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = null;
                                }
                            } catch (IOException e12) {
                                e = e12;
                                z4 = processExec;
                                sb = null;
                                dataOutputStream = dataOutputStream;
                                r3 = WaitFor;
                                r5 = 0;
                            } catch (Exception e13) {
                                e = e13;
                                z4 = processExec;
                                sb = null;
                                dataOutputStream = dataOutputStream;
                                r3 = WaitFor;
                                r4 = 0;
                            }
                        } catch (IOException e14) {
                            e = e14;
                            process2 = processExec;
                            sb = null;
                            dataOutputStream = null;
                            r3 = -1;
                            r5 = dataOutputStream;
                            z4 = process2;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                                if (r5 != 0) {
                                    r5.close();
                                }
                            } else if (r5 != 0) {
                                r5.close();
                            }
                            if (z4 != 0) {
                                z4.destroy();
                            }
                            sb = sb;
                            WaitFor = r3;
                            return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                        } catch (Exception e15) {
                            e = e15;
                            process = processExec;
                            sb = null;
                            dataOutputStream = null;
                            r3 = -1;
                            r4 = dataOutputStream;
                            z4 = process;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                                if (r4 != 0) {
                                    r4.close();
                                }
                            } else if (r4 != 0) {
                                r4.close();
                            }
                            if (z4 != 0) {
                                z4.destroy();
                            }
                            sb = sb;
                            WaitFor = r3;
                            return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                        } catch (Throwable th3) {
                            th = th3;
                            r10 = 0;
                            r9 = processExec;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        sb = null;
                        process2 = null;
                        dataOutputStream = null;
                    } catch (Exception e17) {
                        e = e17;
                        sb = null;
                        process = null;
                        dataOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        r9 = 0;
                        r10 = 0;
                    }
                    return new CommandResult(WaitFor, sb != null ? sb.toString() : null);
                }
            } catch (Throwable th5) {
                th = th5;
                r9 = z4;
                r10 = WaitFor;
                dataOutputStream2 = dataOutputStream;
            }
        }
        return new CommandResult(-1, null);
    }
}
