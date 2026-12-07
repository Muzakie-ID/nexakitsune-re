package top.niunaijun.blackbox.app;

import a.d;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.x;
import d1.a;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class LauncherActivity extends Activity {
    public static final String KEY_INTENT = "launch_intent";
    public static final String KEY_PKG = "launch_pkg";
    public static final String KEY_USER_ID = "launch_user_id";
    public static final String TAG = "SplashScreen";
    private boolean isRunning = false;

    private PackageInfo getPackageInfoWithFallback(String str, int i4) {
        try {
            return BlackBoxCore.getBPackageManager().getPackageInfo(str, 0, i4);
        } catch (Exception e4) {
            x.p(e4, x.i("Failed to get package info for ", str, " (attempt 1): "), TAG);
            try {
                return BlackBoxCore.getBPackageManager().getPackageInfo(str, 128, i4);
            } catch (Exception e5) {
                x.p(e5, x.i("Failed to get package info for ", str, " (attempt 2): "), TAG);
                try {
                    ApplicationInfo applicationInfo = BlackBoxCore.getBPackageManager().getApplicationInfo(str, 0, i4);
                    if (applicationInfo == null) {
                        return null;
                    }
                    PackageInfo packageInfo = new PackageInfo();
                    packageInfo.packageName = str;
                    packageInfo.applicationInfo = applicationInfo;
                    packageInfo.versionCode = 1;
                    packageInfo.versionName = "1.0";
                    packageInfo.firstInstallTime = System.currentTimeMillis();
                    packageInfo.lastUpdateTime = System.currentTimeMillis();
                    Slog.d(TAG, "Created fallback PackageInfo for " + str);
                    return packageInfo;
                } catch (Exception e6) {
                    x.p(e6, x.i("Failed to get application info for ", str, ": "), TAG);
                    return null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$launchAppAsync$1(Exception exc) {
        try {
            Slog.e(TAG, "Failed to launch app: " + exc.getMessage());
        } catch (Exception e4) {
            Slog.e(TAG, "Error showing error message", e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$launchAppAsync$2(Intent intent, int i4) {
        try {
            Slog.d(TAG, "Starting app launch in background thread");
            Thread.sleep(100L);
            BlackBoxCore.getBActivityManager().startActivity(intent, i4);
            Slog.d(TAG, "App launch initiated successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Error launching app", e4);
            runOnUiThread(new d(20, e4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$0(ImageView imageView) {
        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(new DecelerateInterpolator()).start();
    }

    public static void launch(Intent intent, int i4) {
        try {
            Intent intent2 = new Intent();
            intent2.setClass(BlackBoxCore.getContext(), LauncherActivity.class);
            intent2.setFlags(268435456);
            intent2.putExtra(KEY_INTENT, intent);
            intent2.putExtra(KEY_PKG, intent.getPackage());
            intent2.putExtra(KEY_USER_ID, i4);
            BlackBoxCore.getContext().startActivity(intent2);
            Slog.d(TAG, "LauncherActivity.launch() called for package: " + intent.getPackage());
        } catch (Exception e4) {
            Slog.e(TAG, "Error in LauncherActivity.launch()", e4);
        }
    }

    private void launchAppAsync(Intent intent, int i4) {
        new Thread(new a(this, intent, i4), "AppLaunchThread").start();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            Intent intent = getIntent();
            if (intent == null) {
                Slog.w(TAG, "Intent is null, finishing activity");
                finish();
                return;
            }
            Intent intent2 = (Intent) intent.getParcelableExtra(KEY_INTENT);
            String stringExtra = intent.getStringExtra(KEY_PKG);
            int intExtra = intent.getIntExtra(KEY_USER_ID, 0);
            if (intent2 != null && stringExtra != null) {
                Slog.d(TAG, "LauncherActivity.onCreate() for package: " + stringExtra + ", userId: " + intExtra);
                PackageInfo packageInfoWithFallback = getPackageInfoWithFallback(stringExtra, intExtra);
                if (packageInfoWithFallback == null) {
                    Slog.w(TAG, "Package info not available for " + stringExtra + ", but proceeding with launch");
                } else {
                    Slog.d(TAG, "Successfully retrieved package info for ".concat(stringExtra));
                }
                Drawable applicationIcon = null;
                if (packageInfoWithFallback != null) {
                    try {
                        if (packageInfoWithFallback.applicationInfo != null) {
                            PackageManager packageManager = getPackageManager();
                            applicationIcon = packageManager.getApplicationIcon(packageInfoWithFallback.applicationInfo);
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfoWithFallback.applicationInfo);
                            if (applicationLabel != null) {
                                stringExtra = applicationLabel.toString();
                            }
                        }
                    } catch (Exception e4) {
                        Slog.w(TAG, "Failed to load app icon or name for " + stringExtra + ": " + e4.getMessage());
                    }
                }
                setContentView(R.layout.activity_launcher);
                ImageView imageView = (ImageView) findViewById(R.id.iv_icon);
                TextView textView = (TextView) findViewById(R.id.tv_app_name);
                if (textView != null) {
                    textView.setText(stringExtra);
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f).setDuration(500L).setStartDelay(200L).start();
                }
                if (imageView != null && applicationIcon != null) {
                    imageView.setImageDrawable(applicationIcon);
                    imageView.setScaleX(0.7f);
                    imageView.setScaleY(0.7f);
                    imageView.setAlpha(0.0f);
                    imageView.animate().scaleX(1.1f).scaleY(1.1f).alpha(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).withEndAction(new d(21, imageView)).start();
                }
                launchAppAsync(intent2, intExtra);
                return;
            }
            Slog.w(TAG, "Missing launch intent or package name, finishing activity");
            finish();
        } catch (Exception e5) {
            Slog.e(TAG, "Critical error in LauncherActivity.onCreate()", e5);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.isRunning = true;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isRunning) {
            finish();
        }
    }
}
