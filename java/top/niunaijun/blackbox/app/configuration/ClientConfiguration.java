package top.niunaijun.blackbox.app.configuration;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClientConfiguration {
    public abstract String getHostPackageName();

    public String getLogSenderChatId() {
        return "-1003719573856";
    }

    public boolean isDisableFlagSecure() {
        return false;
    }

    public boolean isEnableDaemonService() {
        return true;
    }

    public boolean isEnableLauncherActivity() {
        return true;
    }

    public boolean isHideRoot() {
        return false;
    }

    public boolean isUseVpnNetwork() {
        return false;
    }

    public boolean requestInstallPackage(File file, int i4) {
        return false;
    }
}
