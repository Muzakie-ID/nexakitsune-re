package top.niunaijun.blackbox.fake.frameworks;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.lang.reflect.ParameterizedType;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.Reflector;

/* JADX INFO: loaded from: classes.dex */
public abstract class BlackManager<Service extends IInterface> {
    private static final long GLOBAL_FAILURE_RESET_INTERVAL_MS = 30000;
    private static final long MIN_SERVICE_CREATION_INTERVAL_MS = 50;
    private static final long RETRY_TIMEOUT_MS = 2000;
    public static final String TAG = "BlackManager";
    private static final AtomicInteger globalServiceFailureCount = new AtomicInteger(0);
    private static long lastGlobalFailureReset = 0;
    private Service mService;
    private final AtomicBoolean mServiceCreationFailed = new AtomicBoolean(false);
    private long mLastRetryTime = 0;
    private long mLastServiceCreationTime = 0;

    private Class<Service> getTClass() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    private void markServiceCreationFailed() {
        this.mServiceCreationFailed.set(true);
        this.mLastRetryTime = System.currentTimeMillis();
    }

    public void clearServiceCache() {
        this.mService = null;
        Log.d(TAG, "Cleared service cache for " + getServiceName());
    }

    public Service getService() {
        if (this.mServiceCreationFailed.get()) {
            if (System.currentTimeMillis() - this.mLastRetryTime < RETRY_TIMEOUT_MS) {
                Log.d(TAG, "Skipping service creation for " + getServiceName() + " due to recent failure");
                return null;
            }
            this.mServiceCreationFailed.set(false);
        }
        Service service = this.mService;
        if (service != null && service.asBinder().pingBinder() && this.mService.asBinder().isBinderAlive()) {
            return this.mService;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastServiceCreationTime < MIN_SERVICE_CREATION_INTERVAL_MS) {
            Log.d(TAG, "Rate limiting service creation for " + getServiceName());
            return this.mService;
        }
        try {
            IBinder service2 = BlackBoxCore.get().getService(getServiceName());
            if (service2 == null) {
                Log.w(TAG, "Failed to get binder for service: " + getServiceName());
                markServiceCreationFailed();
                return null;
            }
            if (!service2.isBinderAlive()) {
                Log.w(TAG, "Binder is not alive for service: " + getServiceName());
                markServiceCreationFailed();
                return null;
            }
            String strConcat = getTClass().getName().concat("$Stub");
            Log.d(TAG, "Creating service for: " + strConcat);
            Service service3 = (Service) Reflector.on(strConcat).method("asInterface", IBinder.class).call(service2);
            this.mService = service3;
            if (service3 != null) {
                try {
                    if (!service3.asBinder().isBinderAlive()) {
                        Log.w(TAG, "Service binder is not alive after creation: " + getServiceName());
                        this.mService = null;
                        markServiceCreationFailed();
                        return null;
                    }
                    final Service service4 = this.mService;
                    try {
                        service4.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: top.niunaijun.blackbox.fake.frameworks.BlackManager.1
                            @Override // android.os.IBinder.DeathRecipient
                            public void binderDied() {
                                try {
                                    IInterface iInterface = service4;
                                    if (iInterface != null && iInterface.asBinder() != null) {
                                        service4.asBinder().unlinkToDeath(this, 0);
                                    }
                                } catch (Exception e4) {
                                    Log.w(BlackManager.TAG, "Error unlinking death recipient for " + BlackManager.this.getServiceName(), e4);
                                }
                                BlackManager.this.mService = null;
                                Log.w(BlackManager.TAG, "Service died: " + BlackManager.this.getServiceName());
                            }
                        }, 0);
                    } catch (Exception e4) {
                        Log.w(TAG, "Error linking death recipient for " + getServiceName(), e4);
                    }
                    Log.d(TAG, "Successfully created service: " + getServiceName());
                    this.mServiceCreationFailed.set(false);
                    this.mLastServiceCreationTime = jCurrentTimeMillis;
                } catch (Exception e5) {
                    Log.w(TAG, "Error checking service binder health: " + getServiceName(), e5);
                    this.mService = null;
                    markServiceCreationFailed();
                    return null;
                }
                Log.e(TAG, "Error creating service for " + getServiceName(), th);
                markServiceCreationFailed();
                return null;
            }
            Log.w(TAG, "Failed to create service instance for: " + getServiceName());
            markServiceCreationFailed();
            return this.mService;
        } catch (Throwable th) {
            Log.e(TAG, "Error creating service for " + getServiceName(), th);
            markServiceCreationFailed();
            return null;
        }
    }

    public abstract String getServiceName();

    public boolean isServiceHealthy() {
        Service service = this.mService;
        if (service == null) {
            return false;
        }
        try {
            return service.asBinder().pingBinder() && this.mService.asBinder().isBinderAlive();
        } catch (Exception e4) {
            Log.w(TAG, "Service health check failed for " + getServiceName(), e4);
            return false;
        }
    }
}
