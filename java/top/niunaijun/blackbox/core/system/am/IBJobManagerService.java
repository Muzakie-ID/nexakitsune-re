package top.niunaijun.blackbox.core.system.am;

import android.app.job.JobInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import top.niunaijun.blackbox.entity.JobRecord;

/* JADX INFO: loaded from: classes.dex */
public interface IBJobManagerService extends IInterface {
    public static final String DESCRIPTOR = "top.niunaijun.blackbox.core.system.am.IBJobManagerService";

    public static class Default implements IBJobManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
        public int cancel(String str, int i4, int i5) {
            return 0;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
        public void cancelAll(String str, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
        public JobRecord queryJobRecord(String str, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
        public JobInfo schedule(JobInfo jobInfo, int i4) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IBJobManagerService {
        static final int TRANSACTION_cancel = 4;
        static final int TRANSACTION_cancelAll = 3;
        static final int TRANSACTION_queryJobRecord = 2;
        static final int TRANSACTION_schedule = 1;

        public static class Proxy implements IBJobManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
            public int cancel(String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBJobManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
            public void cancelAll(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBJobManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBJobManagerService.DESCRIPTOR;
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
            public JobRecord queryJobRecord(String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBJobManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (JobRecord) _Parcel.readTypedObject(parcelObtain2, JobRecord.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBJobManagerService
            public JobInfo schedule(JobInfo jobInfo, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBJobManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, jobInfo, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (JobInfo) _Parcel.readTypedObject(parcelObtain2, JobInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBJobManagerService.DESCRIPTOR);
        }

        public static IBJobManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBJobManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBJobManagerService)) ? new Proxy(iBinder) : (IBJobManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(IBJobManagerService.DESCRIPTOR);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(IBJobManagerService.DESCRIPTOR);
                return true;
            }
            if (i4 == 1) {
                JobInfo jobInfoSchedule = schedule((JobInfo) _Parcel.readTypedObject(parcel, JobInfo.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, jobInfoSchedule, 1);
            } else if (i4 == 2) {
                JobRecord jobRecordQueryJobRecord = queryJobRecord(parcel.readString(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, jobRecordQueryJobRecord, 1);
            } else if (i4 == 3) {
                cancelAll(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i4 != 4) {
                    return super.onTransact(i4, parcel, parcel2, i5);
                }
                int iCancel = cancel(parcel.readString(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iCancel);
            }
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t3, int i4) {
            if (t3 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t3.writeToParcel(parcel, i4);
            }
        }
    }

    int cancel(String str, int i4, int i5);

    void cancelAll(String str, int i4);

    JobRecord queryJobRecord(String str, int i4, int i5);

    JobInfo schedule(JobInfo jobInfo, int i4);
}
