package top.niunaijun.blackbox.core.system.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import top.niunaijun.blackbox.core.system.am.a;

/* JADX INFO: loaded from: classes.dex */
public interface IBNotificationManagerService extends IInterface {
    public static final String DESCRIPTOR = "top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService";

    public static class Default implements IBNotificationManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void cancelNotificationWithTag(int i4, String str, int i5) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void createNotificationChannel(NotificationChannel notificationChannel, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void deleteNotificationChannel(String str, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void deleteNotificationChannelGroup(String str, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public void enqueueNotificationWithTag(int i4, String str, Notification notification, int i5) {
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public NotificationChannel getNotificationChannel(String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
        public List<NotificationChannel> getNotificationChannels(String str, int i4) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IBNotificationManagerService {
        static final int TRANSACTION_cancelNotificationWithTag = 9;
        static final int TRANSACTION_createNotificationChannel = 4;
        static final int TRANSACTION_createNotificationChannelGroup = 6;
        static final int TRANSACTION_deleteNotificationChannel = 5;
        static final int TRANSACTION_deleteNotificationChannelGroup = 7;
        static final int TRANSACTION_enqueueNotificationWithTag = 8;
        static final int TRANSACTION_getNotificationChannel = 1;
        static final int TRANSACTION_getNotificationChannelGroups = 3;
        static final int TRANSACTION_getNotificationChannels = 2;

        public static class Proxy implements IBNotificationManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void cancelNotificationWithTag(int i4, String str, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_cancelNotificationWithTag, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void createNotificationChannel(NotificationChannel notificationChannel, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, notificationChannel, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, notificationChannelGroup, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void deleteNotificationChannel(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void deleteNotificationChannelGroup(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public void enqueueNotificationWithTag(int i4, String str, Notification notification, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedObject(parcelObtain, notification, 0);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBNotificationManagerService.DESCRIPTOR;
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public NotificationChannel getNotificationChannel(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return a.d(_Parcel.readTypedObject(parcelObtain2, NotificationChannel.CREATOR));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(NotificationChannelGroup.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
            public List<NotificationChannel> getNotificationChannels(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBNotificationManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(NotificationChannel.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBNotificationManagerService.DESCRIPTOR);
        }

        public static IBNotificationManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBNotificationManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBNotificationManagerService)) ? new Proxy(iBinder) : (IBNotificationManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(IBNotificationManagerService.DESCRIPTOR);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(IBNotificationManagerService.DESCRIPTOR);
                return true;
            }
            switch (i4) {
                case 1:
                    NotificationChannel notificationChannel = getNotificationChannel(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, notificationChannel, 1);
                    return true;
                case 2:
                    List<NotificationChannel> notificationChannels = getNotificationChannels(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, notificationChannels, 1);
                    return true;
                case 3:
                    List<NotificationChannelGroup> notificationChannelGroups = getNotificationChannelGroups(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, notificationChannelGroups, 1);
                    return true;
                case 4:
                    createNotificationChannel(a.d(_Parcel.readTypedObject(parcel, NotificationChannel.CREATOR)), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    deleteNotificationChannel(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    createNotificationChannelGroup(a.f(_Parcel.readTypedObject(parcel, NotificationChannelGroup.CREATOR)), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    deleteNotificationChannelGroup(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    enqueueNotificationWithTag(parcel.readInt(), parcel.readString(), (Notification) _Parcel.readTypedObject(parcel, Notification.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_cancelNotificationWithTag /* 9 */:
                    cancelNotificationWithTag(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i4, parcel, parcel2, i5);
            }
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
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i4) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i5 = 0; i5 < size; i5++) {
                parcel.writeTypedObject(list.get(i5), i4);
            }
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

    void cancelNotificationWithTag(int i4, String str, int i5);

    void createNotificationChannel(NotificationChannel notificationChannel, int i4);

    void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i4);

    void deleteNotificationChannel(String str, int i4);

    void deleteNotificationChannelGroup(String str, int i4);

    void enqueueNotificationWithTag(int i4, String str, Notification notification, int i5);

    NotificationChannel getNotificationChannel(String str, int i4);

    List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i4);

    List<NotificationChannel> getNotificationChannels(String str, int i4);
}
