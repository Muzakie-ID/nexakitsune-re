package top.niunaijun.blackbox.proxy;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.lifecycle.x;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.core.system.am.a;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.StoragePermissionHelper;

/* JADX INFO: loaded from: classes.dex */
public class ProxyVpnService extends VpnService {
    private static final String CHANNEL_ID = "BlackBoxVPN";
    private static final int NOTIFICATION_ID = 1001;
    private static final String TAG = "ProxyVpnService";
    private ParcelFileDescriptor mVpnInterface = null;
    private boolean mIsEstablished = false;
    private Thread mNetworkThread = null;

    private Notification createNotification() {
        return (Build.VERSION.SDK_INT >= 26 ? a.b(this) : new Notification.Builder(this)).setContentTitle("BlackBox VPN Active").setContentText("Managing network access for sandboxed apps").setSmallIcon(R.drawable.ic_dialog_info).setOngoing(true).setPriority(-1).build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelC = a.c();
            notificationChannelC.setDescription("VPN service for BlackBox network access");
            notificationChannelC.setShowBadge(false);
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelC);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reestablishVpn() {
        try {
            Slog.d(TAG, "Attempting to re-establish VPN connection");
            stopVpn();
            Thread.sleep(1000L);
            establishVpn();
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Failed to re-establish VPN: "), TAG);
        }
    }

    private void startNetworkHandling() {
        Thread thread = this.mNetworkThread;
        if (thread != null && thread.isAlive()) {
            this.mNetworkThread.interrupt();
        }
        Thread thread2 = new Thread(new Runnable() { // from class: top.niunaijun.blackbox.proxy.ProxyVpnService.2
            @Override // java.lang.Runnable
            public void run() {
                while (ProxyVpnService.this.mIsEstablished && ProxyVpnService.this.mVpnInterface != null && !Thread.interrupted()) {
                    try {
                        Thread.sleep(10000L);
                        Slog.d(ProxyVpnService.TAG, "VPN interface active, monitoring network...");
                        if (ProxyVpnService.this.mVpnInterface != null) {
                            try {
                                ProxyVpnService.this.mVpnInterface.getFd();
                            } catch (Exception unused) {
                                Slog.w(ProxyVpnService.TAG, "VPN interface appears to be closed, re-establishing...");
                                ProxyVpnService.this.reestablishVpn();
                                return;
                            }
                        }
                    } catch (InterruptedException e4) {
                        Slog.w(ProxyVpnService.TAG, "Network monitoring interrupted: " + e4.getMessage());
                        return;
                    } catch (Exception e5) {
                        x.l(e5, new StringBuilder("Error in network monitoring: "), ProxyVpnService.TAG);
                        return;
                    }
                }
            }
        }, "BlackBoxNetworkHandler");
        this.mNetworkThread = thread2;
        thread2.start();
        Slog.d(TAG, "Network handling thread started");
    }

    private void stopVpn() {
        this.mIsEstablished = false;
        Thread thread = this.mNetworkThread;
        if (thread != null) {
            thread.interrupt();
            this.mNetworkThread = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.mVpnInterface;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
                this.mVpnInterface = null;
                Slog.d(TAG, "VPN interface closed");
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error closing VPN interface: "), TAG);
            }
        }
    }

    public void establishVpn() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Slog.d(TAG, "Starting VPN establishment...");
            if (System.currentTimeMillis() - jCurrentTimeMillis > JarConfig.MAX_RETRY_DELAY_MS) {
                Slog.w(TAG, "VPN establishment timeout, aborting");
                return;
            }
            VpnService.Builder builder = new VpnService.Builder(this);
            builder.setSession("BlackBox VPN");
            builder.addAddress("10.0.0.2", 32);
            builder.addRoute("0.0.0.0", 0);
            builder.addDnsServer("8.8.8.8");
            builder.addDnsServer("8.8.4.4");
            builder.addAllowedApplication(getPackageName());
            builder.setSession("BlackBox Internet Access");
            Slog.d(TAG, "VPN builder configured, establishing interface...");
            if (System.currentTimeMillis() - jCurrentTimeMillis > JarConfig.MAX_RETRY_DELAY_MS) {
                Slog.w(TAG, "VPN establishment timeout before establish(), aborting");
                return;
            }
            ParcelFileDescriptor parcelFileDescriptorEstablish = builder.establish();
            this.mVpnInterface = parcelFileDescriptorEstablish;
            if (parcelFileDescriptorEstablish != null) {
                this.mIsEstablished = true;
                Slog.d(TAG, "VPN interface established successfully");
                startNetworkHandling();
            } else {
                Slog.e(TAG, "Failed to establish VPN interface - builder.establish() returned null");
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis > JarConfig.MAX_RETRY_DELAY_MS) {
                Slog.w(TAG, "VPN establishment took too long: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            }
        } catch (Exception e4) {
            Slog.e(TAG, "Error establishing VPN: " + e4.getMessage());
            e4.printStackTrace();
            this.mIsEstablished = false;
        }
    }

    public ParcelFileDescriptor getVpnInterface() {
        return this.mVpnInterface;
    }

    public boolean isEstablished() {
        return this.mIsEstablished && this.mVpnInterface != null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Slog.d(TAG, "ProxyVpnService created");
        createNotificationChannel();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopVpn();
        Slog.d(TAG, "ProxyVpnService destroyed");
    }

    @Override // android.net.VpnService
    public void onRevoke() {
        super.onRevoke();
        Slog.w(TAG, "VPN service revoked by user");
        stopVpn();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        Slog.d(TAG, "ProxyVpnService started");
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(StoragePermissionHelper.REQUEST_CODE_STORAGE_PERMISSION, createNotification(), 1073741824);
            } else {
                startForeground(1001, createNotification());
            }
            Slog.d(TAG, "Foreground service started successfully");
            new Thread(new Runnable() { // from class: top.niunaijun.blackbox.proxy.ProxyVpnService.1
                @Override // java.lang.Runnable
                public void run() {
                    ProxyVpnService.this.establishVpn();
                }
            }, "VPNEstablishment").start();
            return 1;
        } catch (Exception e4) {
            Slog.e(TAG, "Critical error in onStartCommand: " + e4.getMessage(), e4);
            stopSelf();
            return 2;
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        if (i4 >= 60) {
            Slog.d(TAG, "Memory trim requested, optimizing VPN service");
        }
    }
}
