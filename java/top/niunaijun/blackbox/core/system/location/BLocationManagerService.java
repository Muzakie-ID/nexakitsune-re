package top.niunaijun.blackbox.core.system.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.SparseArray;
import black.android.location.BRILocationListener;
import black.android.location.BRILocationListenerStub;
import f.o0;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.entity.location.BLocation;
import top.niunaijun.blackbox.entity.location.BLocationConfig;
import top.niunaijun.blackbox.utils.CloseUtils;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class BLocationManagerService extends IBLocationManagerService.Stub implements ISystemService {
    public static final String TAG = "BLocationManagerService";
    private static final BLocationManagerService sService = new BLocationManagerService();
    private final SparseArray<HashMap<String, BLocationConfig>> mLocationConfigs = new SparseArray<>();
    private final BLocationConfig mGlobalConfig = new BLocationConfig();
    private final Map<IBinder, LocationRecord> mLocationListeners = new HashMap();
    private final Executor mThreadPool = Executors.newCachedThreadPool();

    private void addTask(IBinder iBinder) {
        this.mThreadPool.execute(new o0(this, 9, iBinder));
    }

    public static BLocationManagerService get() {
        return sService;
    }

    private BLocationConfig getOrCreateConfig(int i4, String str) {
        BLocationConfig bLocationConfig;
        synchronized (this.mLocationConfigs) {
            try {
                HashMap<String, BLocationConfig> map = this.mLocationConfigs.get(i4);
                if (map == null) {
                    map = new HashMap<>();
                    this.mLocationConfigs.put(i4, map);
                }
                bLocationConfig = map.get(str);
                if (bLocationConfig == null) {
                    bLocationConfig = new BLocationConfig();
                    bLocationConfig.pattern = 0;
                    map.put(str, bLocationConfig);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bLocationConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addTask$0(IInterface iInterface, BLocation bLocation) {
        BRILocationListener.get(iInterface).onLocationChanged(bLocation.convert2SystemLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addTask$1(IBinder iBinder) {
        BLocation location;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BLocation bLocation = null;
        while (iBinder.pingBinder()) {
            IInterface iInterfaceAsInterface = BRILocationListenerStub.get().asInterface(iBinder);
            LocationRecord locationRecord = this.mLocationListeners.get(iBinder);
            if (locationRecord != null && (location = getLocation(locationRecord.userId, locationRecord.packageName)) != null) {
                if (!location.equals(bLocation) || System.currentTimeMillis() - jCurrentTimeMillis >= 3000) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    BlackBoxCore.get().getHandler().post(new o0(iInterfaceAsInterface, 8, location));
                    bLocation = location;
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public List<BCell> getAllCell(int i4, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i4, str);
        int i5 = orCreateConfig.pattern;
        if (i5 == 1) {
            return this.mGlobalConfig.allCell;
        }
        if (i5 != 2) {
            return null;
        }
        return orCreateConfig.allCell;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public BCell getCell(int i4, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i4, str);
        int i5 = orCreateConfig.pattern;
        if (i5 == 1) {
            return this.mGlobalConfig.cell;
        }
        if (i5 != 2) {
            return null;
        }
        return orCreateConfig.cell;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public BLocation getGlobalLocation() {
        BLocation bLocation;
        synchronized (this.mGlobalConfig) {
            bLocation = this.mGlobalConfig.location;
        }
        return bLocation;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public List<BCell> getGlobalNeighboringCell() {
        List<BCell> list;
        synchronized (this.mGlobalConfig) {
            list = this.mGlobalConfig.neighboringCellInfo;
        }
        return list;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public BLocation getLocation(int i4, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i4, str);
        int i5 = orCreateConfig.pattern;
        if (i5 == 1) {
            return this.mGlobalConfig.location;
        }
        if (i5 != 2) {
            return null;
        }
        return orCreateConfig.location;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public List<BCell> getNeighboringCell(int i4, String str) {
        List<BCell> list;
        synchronized (this.mLocationConfigs) {
            list = getOrCreateConfig(i4, str).allCell;
        }
        return list;
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public int getPattern(int i4, String str) {
        int i5;
        synchronized (this.mLocationConfigs) {
            i5 = getOrCreateConfig(i4, str).pattern;
        }
        return i5;
    }

    public void loadConfig() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e4;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                if (!BEnvironment.getFakeLocationConf().exists()) {
                    parcelObtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(BEnvironment.getFakeLocationConf());
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                    parcelObtain.setDataPosition(0);
                    synchronized (this.mGlobalConfig) {
                        this.mGlobalConfig.refresh(parcelObtain);
                    }
                    synchronized (this.mLocationConfigs) {
                        try {
                            this.mLocationConfigs.clear();
                            int i4 = parcelObtain.readInt();
                            for (int i5 = 0; i5 < i4; i5++) {
                                int i6 = parcelObtain.readInt();
                                HashMap<String, BLocationConfig> hashMap = parcelObtain.readHashMap(BLocationConfig.class.getClassLoader());
                                this.mLocationConfigs.put(i6, hashMap);
                                Slog.d(TAG, "load userId: " + i6 + ", config: " + hashMap);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    parcelObtain.recycle();
                    CloseUtils.close(fileInputStream);
                    return;
                } catch (Exception e5) {
                    e4 = e5;
                }
            } catch (Throwable th3) {
                th = th3;
                parcelObtain.recycle();
                CloseUtils.close(null);
                throw th;
            }
        } catch (Exception e6) {
            fileInputStream = null;
            e4 = e6;
        } catch (Throwable th4) {
            th = th4;
            parcelObtain.recycle();
            CloseUtils.close(null);
            throw th;
        }
        e4.printStackTrace();
        Slog.d(TAG, "bad config");
        FileUtils.deleteDir(BEnvironment.getFakeLocationConf());
        parcelObtain.recycle();
        CloseUtils.close(fileInputStream);
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void removeUpdates(IBinder iBinder) {
        if (iBinder == null || !iBinder.pingBinder()) {
            return;
        }
        this.mLocationListeners.remove(iBinder);
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void requestLocationUpdates(final IBinder iBinder, String str, int i4) throws RemoteException {
        if (iBinder == null || !iBinder.pingBinder() || this.mLocationListeners.containsKey(iBinder)) {
            return;
        }
        iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: top.niunaijun.blackbox.core.system.location.BLocationManagerService.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                iBinder.unlinkToDeath(this, 0);
                BLocationManagerService.this.mLocationListeners.remove(iBinder);
            }
        }, 0);
        this.mLocationListeners.put(iBinder, new LocationRecord(str, i4));
        addTask(iBinder);
    }

    public void save() {
        synchronized (this.mGlobalConfig) {
            synchronized (this.mLocationConfigs) {
                Parcel parcelObtain = Parcel.obtain();
                AtomicFile atomicFile = new AtomicFile(BEnvironment.getFakeLocationConf());
                FileOutputStream fileOutputStreamStartWrite = null;
                try {
                    this.mGlobalConfig.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(this.mLocationConfigs.size());
                    for (int i4 = 0; i4 < this.mLocationConfigs.size(); i4++) {
                        int iKeyAt = this.mLocationConfigs.keyAt(i4);
                        HashMap<String, BLocationConfig> mapValueAt = this.mLocationConfigs.valueAt(i4);
                        parcelObtain.writeInt(iKeyAt);
                        parcelObtain.writeMap(mapValueAt);
                    }
                    parcelObtain.setDataPosition(0);
                    fileOutputStreamStartWrite = atomicFile.startWrite();
                    FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    parcelObtain.recycle();
                    CloseUtils.close(fileOutputStreamStartWrite);
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        parcelObtain.recycle();
                        CloseUtils.close(fileOutputStreamStartWrite);
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        CloseUtils.close(fileOutputStreamStartWrite);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setAllCell(int i4, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i4, str).allCell = list;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setCell(int i4, String str, BCell bCell) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i4, str).cell = bCell;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setGlobalAllCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.allCell = list;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setGlobalCell(BCell bCell) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.cell = bCell;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setGlobalLocation(BLocation bLocation) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.location = bLocation;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setGlobalNeighboringCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.neighboringCellInfo = list;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setLocation(int i4, String str, BLocation bLocation) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i4, str).location = bLocation;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setNeighboringCell(int i4, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i4, str).allCell = list;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.location.IBLocationManagerService
    public void setPattern(int i4, String str, int i5) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i4, str).pattern = i5;
            save();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() throws Throwable {
        loadConfig();
        Iterator<IBinder> it = this.mLocationListeners.keySet().iterator();
        while (it.hasNext()) {
            addTask(it.next());
        }
    }
}
