package top.niunaijun.blackbox.fake.service;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.x;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.fake.provider.FileProviderHandler;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.ComponentUtils;
import top.niunaijun.blackbox.utils.MethodParameterUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;
import top.niunaijun.blackbox.utils.compat.StartActivityCompat;

/* JADX INFO: loaded from: classes.dex */
public class ActivityManagerCommonProxy {
    private static final String ACTION_REQUEST_PERMISSIONS_PREFIX = "android.content.pm.action.REQUEST_PERMISSIONS";
    private static final String EXTRA_REQUEST_PERMISSIONS_NAMES = "android.content.pm.extra.REQUEST_PERMISSIONS_NAMES";
    private static final String EXTRA_REQUEST_PERMISSIONS_RESULTS = "android.content.pm.extra.REQUEST_PERMISSIONS_RESULTS";
    private static final boolean GRANT_ALL_REQUESTED_PERMISSIONS = true;
    private static final int START_INTENT_NOT_RESOLVED = -91;
    public static final String TAG = "CommonStub";
    private static final String TIKTOK_REDIRECT_PREFIX = "https://www.capcut.net/imlv/thirdparty-auth-redirect";

    @ProxyMethod("activityDestroyed")
    public static class ActivityDestroyed extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            BlackBoxCore.getBActivityManager().onActivityDestroyed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityResumed")
    public static class ActivityResumed extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            BlackBoxCore.getBActivityManager().onActivityResumed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("finishActivity")
    public static class FinishActivity extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            BlackBoxCore.getBActivityManager().onFinishActivity((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getAppTasks")
    public static class GetAppTasks extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startActivities")
    public static class StartActivities extends MethodHook {
        public int getIntents() {
            return BuildCompat.isR() ? 3 : 2;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int intents = getIntents();
            Intent[] intentArr = (Intent[]) objArr[intents];
            String[] strArr = (String[]) objArr[intents + 1];
            IBinder iBinder = (IBinder) objArr[intents + 2];
            Bundle bundle = (Bundle) objArr[intents + 3];
            if (!ComponentUtils.isSelf(intentArr)) {
                return method.invoke(obj, objArr);
            }
            for (Intent intent : intentArr) {
                intent.setExtrasClassLoader(obj.getClass().getClassLoader());
            }
            return Integer.valueOf(BlackBoxCore.getBActivityManager().startActivities(BActivityThread.getUserId(), intentArr, strArr, iBinder, bundle));
        }
    }

    @ProxyMethod("startActivity")
    public static class StartActivity extends MethodHook {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Intent getIntent(Object[] objArr) {
            Object obj = objArr[BuildCompat.isR() ? (char) 3 : (char) 2];
            if (obj instanceof Intent) {
                return (Intent) obj;
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof Intent) {
                    return (Intent) obj2;
                }
            }
            return null;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Activity activityFindActivity;
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            Intent intent = getIntent(objArr);
            Slog.d(ActivityManagerCommonProxy.TAG, "Hook in : " + intent);
            if (ActivityManagerCommonProxy.handleRequestPermissionsIntent(objArr, intent)) {
                return 0;
            }
            if (ActivityManagerCommonProxy.isOAuthBrowserIntent(intent)) {
                if (ActivityManagerCommonProxy.isTikTokAuthorizeIntent(intent) && (activityFindActivity = ActivityManagerCommonProxy.findActivity(StartActivityCompat.getResultTo(objArr))) != null && ActivityManagerCommonProxy.showOAuthWebView(activityFindActivity, intent.getData())) {
                    Slog.w(ActivityManagerCommonProxy.TAG, "TikTok OAuth dialihkan ke WebView internal");
                    return 0;
                }
                Slog.w(ActivityManagerCommonProxy.TAG, "Blocked OAuth browser launch: " + intent.getDataString());
                return Integer.valueOf(ActivityManagerCommonProxy.START_INTENT_NOT_RESOLVED);
            }
            if (intent.getParcelableExtra("_B_|_target_") != null) {
                return method.invoke(obj, objArr);
            }
            if (ComponentUtils.isRequestInstall(intent)) {
                File fileConvertFile = FileProviderHandler.convertFile(BActivityThread.getApplication(), intent.getData());
                if (fileConvertFile != null && fileConvertFile.exists()) {
                    try {
                        PackageInfo packageArchiveInfo = BlackBoxCore.getPackageManager().getPackageArchiveInfo(fileConvertFile.getAbsolutePath(), 0);
                        if (packageArchiveInfo != null) {
                            String str = packageArchiveInfo.packageName;
                            if (str.equals(BlackBoxCore.getHostPkg())) {
                                Slog.w(ActivityManagerCommonProxy.TAG, "Blocked attempt to install BlackBox app from within BlackBox: ".concat(str));
                                return 0;
                            }
                        }
                    } catch (Exception e4) {
                        x.p(e4, new StringBuilder("Could not verify if this is BlackBox app: "), ActivityManagerCommonProxy.TAG);
                    }
                }
                if (BlackBoxCore.get().requestInstallPackage(fileConvertFile, BActivityThread.getUserId())) {
                    return 0;
                }
                intent.setData(FileProviderHandler.convertFileUri(BActivityThread.getApplication(), intent.getData()));
                return method.invoke(obj, objArr);
            }
            String dataString = intent.getDataString();
            if (dataString != null) {
                if (dataString.equals("package:" + BActivityThread.getAppPackageName())) {
                    intent.setData(Uri.parse("package:" + BlackBoxCore.getHostPkg()));
                }
            }
            ResolveInfo resolveInfoResolveActivity = BlackBoxCore.getBPackageManager().resolveActivity(intent, 128, StartActivityCompat.getResolvedType(objArr), BActivityThread.getUserId());
            if (resolveInfoResolveActivity == null) {
                String str2 = intent.getPackage();
                if (intent.getPackage() == null && intent.getComponent() == null) {
                    intent.setPackage(BActivityThread.getAppPackageName());
                } else {
                    str2 = intent.getPackage();
                }
                ResolveInfo resolveInfoResolveActivity2 = BlackBoxCore.getBPackageManager().resolveActivity(intent, 128, StartActivityCompat.getResolvedType(objArr), BActivityThread.getUserId());
                if (resolveInfoResolveActivity2 == null) {
                    intent.setPackage(str2);
                    return method.invoke(obj, objArr);
                }
                resolveInfoResolveActivity = resolveInfoResolveActivity2;
            }
            intent.setExtrasClassLoader(obj.getClass().getClassLoader());
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            BlackBoxCore.getBActivityManager().startActivityAms(BActivityThread.getUserId(), StartActivityCompat.getIntent(objArr), StartActivityCompat.getResolvedType(objArr), StartActivityCompat.getResultTo(objArr), StartActivityCompat.getResultWho(objArr), StartActivityCompat.getRequestCode(objArr), StartActivityCompat.getFlags(objArr), StartActivityCompat.getOptions(objArr));
            return 0;
        }
    }

    @ProxyMethod("startIntentSenderForResult")
    public static class StartIntentSenderForResult extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCallingActivity")
    public static class getCallingActivity extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BlackBoxCore.getBActivityManager().getCallingActivity((IBinder) objArr[0], BActivityThread.getUserId());
        }
    }

    @ProxyMethod("getCallingPackage")
    public static class getCallingPackage extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BlackBoxCore.getBActivityManager().getCallingPackage((IBinder) objArr[0], BActivityThread.getUserId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Activity findActivity(Object obj) {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread == null || obj == null) {
                return null;
            }
            try {
                Method declaredMethod = objMainThread.getClass().getDeclaredMethod("getActivity", IBinder.class);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(objMainThread, obj);
                if (objInvoke instanceof Activity) {
                    return (Activity) objInvoke;
                }
            } catch (Throwable unused) {
            }
            Field declaredField = objMainThread.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Object obj2 = ((Map) declaredField.get(objMainThread)).get(obj);
            if (obj2 != null) {
                Field declaredField2 = obj2.getClass().getDeclaredField("activity");
                declaredField2.setAccessible(true);
                Object obj3 = declaredField2.get(obj2);
                if (obj3 instanceof Activity) {
                    return (Activity) obj3;
                }
            }
        } catch (Throwable th) {
            Slog.w(TAG, "findActivity failed: " + th.getMessage());
        }
        return null;
    }

    public static boolean handleRequestPermissionsIntent(Object[] objArr, Intent intent) {
        final String[] stringArrayExtra;
        try {
            String action = intent.getAction();
            if (action == null || !action.startsWith(ACTION_REQUEST_PERMISSIONS_PREFIX) || (stringArrayExtra = intent.getStringArrayExtra(EXTRA_REQUEST_PERMISSIONS_NAMES)) == null) {
                return false;
            }
            IBinder resultTo = StartActivityCompat.getResultTo(objArr);
            final int iIntValue = Integer.valueOf(StartActivityCompat.getRequestCode(objArr)).intValue();
            final Activity activityFindActivity = findActivity(resultTo);
            if (activityFindActivity == null) {
                BBDiag.log(TAG, "REQUEST_PERMISSIONS: Activity tidak ditemukan, diteruskan ke sistem");
                return false;
            }
            final int[] iArr = new int[stringArrayExtra.length];
            for (int i4 = 0; i4 < stringArrayExtra.length; i4++) {
                iArr[i4] = shouldGrant(stringArrayExtra[i4]) ? 0 : -1;
            }
            final Intent intent2 = new Intent();
            intent2.putExtra(EXTRA_REQUEST_PERMISSIONS_NAMES, stringArrayExtra);
            intent2.putExtra(EXTRA_REQUEST_PERMISSIONS_RESULTS, iArr);
            BBDiag.log(TAG, "REQUEST_PERMISSIONS dijawab langsung: " + Arrays.toString(stringArrayExtra) + " requestCode=" + iIntValue);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: top.niunaijun.blackbox.fake.service.ActivityManagerCommonProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Method declaredMethod = Activity.class.getDeclaredMethod("dispatchRequestPermissionsResult", Integer.TYPE, Intent.class);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(activityFindActivity, Integer.valueOf(iIntValue), intent2);
                    } catch (Throwable th) {
                        Slog.w(ActivityManagerCommonProxy.TAG, "dispatchRequestPermissionsResult gagal, memanggil onRequestPermissionsResult langsung: " + th);
                        try {
                            activityFindActivity.onRequestPermissionsResult(iIntValue, stringArrayExtra, iArr);
                        } catch (Throwable th2) {
                            Slog.w(ActivityManagerCommonProxy.TAG, "onRequestPermissionsResult gagal: " + th2);
                        }
                    }
                }
            });
            return true;
        } catch (Throwable th) {
            Slog.w(TAG, "handleRequestPermissionsIntent failed: " + th.getMessage());
            return false;
        }
    }

    private static boolean isHostOrSubdomain(String str, String str2) {
        if (!str.equals(str2)) {
            if (!str.endsWith("." + str2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isOAuthBrowserIntent(Intent intent) {
        Uri data;
        String host;
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction()) || (data = intent.getData()) == null) {
            return false;
        }
        String scheme = data.getScheme();
        if ((!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) || (host = data.getHost()) == null) {
            return false;
        }
        String lowerCase = host.toLowerCase();
        String path = data.getPath();
        String lowerCase2 = path == null ? "" : path.toLowerCase();
        if (isHostOrSubdomain(lowerCase, "facebook.com")) {
            return lowerCase2.contains("/dialog/oauth");
        }
        if (isHostOrSubdomain(lowerCase, "tiktok.com") || isHostOrSubdomain(lowerCase, "tiktokv.com") || isHostOrSubdomain(lowerCase, "musical.ly")) {
            return lowerCase2.contains("authorize") || lowerCase2.contains("oauth");
        }
        return false;
    }

    private static boolean isStorageOrMediaPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.READ_EXTERNAL_STORAGE") || str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_MEDIA_IMAGES") || str.equals("android.permission.READ_MEDIA_VIDEO") || str.equals("android.permission.READ_MEDIA_AUDIO") || str.equals("android.permission.READ_MEDIA_VISUAL") || str.equals("android.permission.READ_MEDIA_AURAL") || str.equals("android.permission.ACCESS_MEDIA_LOCATION") || str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_IMAGES_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VIDEO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AUDIO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AURAL_USER_SELECTED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTikTokAuthorizeIntent(Intent intent) {
        Uri data = intent == null ? null : intent.getData();
        if (data == null || data.getHost() == null) {
            return false;
        }
        return isHostOrSubdomain(data.getHost().toLowerCase(), "tiktok.com") && (data.getPath() == null ? "" : data.getPath().toLowerCase()).contains("authorize");
    }

    private static boolean shouldGrant(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean showOAuthWebView(final Activity activity, final Uri uri) {
        if (activity == null || uri == null) {
            return false;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: top.niunaijun.blackbox.fake.service.ActivityManagerCommonProxy.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Dialog dialog = new Dialog(activity, R.style.Theme.DeviceDefault.Light.NoActionBar);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    linearLayout.setFitsSystemWindows(true);
                    TextView textView = new TextView(activity);
                    textView.setText("Tutup");
                    textView.setTextSize(16.0f);
                    textView.setPadding(40, 30, 40, 30);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: top.niunaijun.blackbox.fake.service.ActivityManagerCommonProxy.2.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    final WebView webView = new WebView(activity);
                    WebSettings settings = webView.getSettings();
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setUserAgentString(settings.getUserAgentString().replace("; wv", ""));
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(webView, true);
                    webView.setWebViewClient(new WebViewClient() { // from class: top.niunaijun.blackbox.fake.service.ActivityManagerCommonProxy.2.2
                        private boolean handleNavigation(Uri uri2) {
                            if (uri2 == null) {
                                return false;
                            }
                            if (!uri2.toString().startsWith(ActivityManagerCommonProxy.TIKTOK_REDIRECT_PREFIX)) {
                                String scheme = uri2.getScheme();
                                return (scheme == null || scheme.equals("http") || scheme.equals("https")) ? false : true;
                            }
                            dialog.dismiss();
                            try {
                                Intent intent = new Intent("android.intent.action.VIEW", uri2);
                                intent.setPackage(BActivityThread.getAppPackageName());
                                activity.startActivity(intent);
                            } catch (Throwable th) {
                                Slog.w(ActivityManagerCommonProxy.TAG, "Gagal mengirim redirect OAuth ke aplikasi virtual: " + th);
                            }
                            return true;
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                            return handleNavigation(webResourceRequest.getUrl());
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                            return handleNavigation(Uri.parse(str));
                        }
                    });
                    dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: top.niunaijun.blackbox.fake.service.ActivityManagerCommonProxy.2.3
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            try {
                                webView.stopLoading();
                                webView.destroy();
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    linearLayout.addView(webView, new LinearLayout.LayoutParams(-1, -1));
                    dialog.setContentView(linearLayout);
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setLayout(-1, -1);
                    }
                    dialog.show();
                    webView.loadUrl(uri.toString());
                } catch (Throwable th) {
                    Slog.w(ActivityManagerCommonProxy.TAG, "showOAuthWebView gagal: " + th);
                }
            }
        });
        return true;
    }
}
