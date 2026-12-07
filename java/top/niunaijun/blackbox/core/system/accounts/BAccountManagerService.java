package top.niunaijun.blackbox.core.system.accounts;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.lifecycle.x;
import black.com.android.internal.BRRstyleable;
import black.com.android.internal.RstyleableStatic;
import d3.g;
import f.c;
import j$.util.Objects;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.core.system.pm.PackageMonitor;
import top.niunaijun.blackbox.utils.ArrayUtils;
import top.niunaijun.blackbox.utils.CloseUtils;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.AccountManagerCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public class BAccountManagerService extends IBAccountManagerService.Stub implements ISystemService, PackageMonitor {
    private static final int MESSAGE_COPY_SHARED_ACCOUNT = 4;
    private static final int MESSAGE_TIMED_OUT = 3;
    private static final String TAG = "AccountManagerService";
    private static BAccountManagerService sService = new BAccountManagerService();
    private static final Account[] EMPTY_ACCOUNT_ARRAY = new Account[0];
    private final Map<Integer, BUserAccounts> mUserAccountsMap = new HashMap();
    private final AuthenticatorCache mAuthenticatorCache = new AuthenticatorCache(0);
    private final LinkedList<TokenCache> mTokenCaches = new LinkedList<>();
    private final LinkedHashMap<String, Session> mSessions = new LinkedHashMap<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Context mContext = BlackBoxCore.getContext();
    private final BPackageManagerService mPms = BPackageManagerService.get();

    public static final class AuthenticatorCache {
        final Map<String, AuthenticatorInfo> authenticators;

        public /* synthetic */ AuthenticatorCache(int i4) {
            this();
        }

        private AuthenticatorCache() {
            this.authenticators = new HashMap();
        }
    }

    public static final class AuthenticatorInfo {
        final AuthenticatorDescription desc;
        final ServiceInfo serviceInfo;

        public AuthenticatorInfo(AuthenticatorDescription authenticatorDescription, ServiceInfo serviceInfo) {
            this.desc = authenticatorDescription;
            this.serviceInfo = serviceInfo;
        }
    }

    public class GetAccountsByTypeAndFeatureSession extends Session {
        private volatile Account[] mAccountsOfType;
        private volatile ArrayList<Account> mAccountsWithFeatures;
        private volatile int mCurrentAccount;
        private final String[] mFeatures;
        private final boolean mIncludeManagedNotVisible;
        private final String mPackageName;
        private final int mUserId;

        public GetAccountsByTypeAndFeatureSession(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i4, String str2, boolean z3) {
            super(BAccountManagerService.this, bUserAccounts, iAccountManagerResponse, str, false, true, null, false);
            this.mAccountsOfType = null;
            this.mAccountsWithFeatures = null;
            this.mCurrentAccount = 0;
            this.mUserId = i4;
            this.mFeatures = strArr;
            this.mPackageName = str2;
            this.mIncludeManagedNotVisible = z3;
        }

        public void checkAccount() {
            if (this.mCurrentAccount >= this.mAccountsOfType.length) {
                sendResult();
                return;
            }
            IAccountAuthenticator iAccountAuthenticator = this.mAuthenticator;
            if (iAccountAuthenticator != null) {
                try {
                    iAccountAuthenticator.hasFeatures(this, this.mAccountsOfType[this.mCurrentAccount], this.mFeatures);
                } catch (RemoteException unused) {
                    onError(1, "remote exception");
                }
            } else if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "checkAccount: aborting session since we are no longer connected to the authenticator, " + toDebugString());
            }
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            this.mNumResults++;
            if (bundle == null) {
                onError(5, "null bundle");
                return;
            }
            if (bundle.getBoolean("booleanResult", false)) {
                this.mAccountsWithFeatures.add(this.mAccountsOfType[this.mCurrentAccount]);
            }
            this.mCurrentAccount++;
            checkAccount();
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
        public void run() {
            this.mAccountsOfType = BAccountManagerService.this.getAccountsFromCache(this.mAccounts, this.mAccountType, this.mPackageName, this.mIncludeManagedNotVisible);
            this.mAccountsWithFeatures = new ArrayList<>(this.mAccountsOfType.length);
            this.mCurrentAccount = 0;
            checkAccount();
        }

        public void sendResult() {
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    int size = this.mAccountsWithFeatures.size();
                    Account[] accountArr = new Account[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        accountArr[i4] = this.mAccountsWithFeatures.get(i4);
                    }
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onResult() on response " + responseAndClose);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArray("accounts", accountArr);
                    responseAndClose.onResult(bundle);
                } catch (RemoteException e4) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "failure while notifying response", e4);
                    }
                }
            }
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
        public String toDebugString(long j4) {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toDebugString(j4));
            sb.append(", getAccountsByTypeAndFeatures, ");
            String[] strArr = this.mFeatures;
            sb.append(strArr != null ? TextUtils.join(",", strArr) : null);
            return sb.toString();
        }
    }

    public class RemoveAccountSession extends Session {
        final Account mAccount;

        public RemoveAccountSession(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, Account account, boolean z3) {
            super(BAccountManagerService.this, bUserAccounts, iAccountManagerResponse, account.type, z3, true, account.name, false);
            this.mAccount = account;
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            if (bundle != null && bundle.containsKey("booleanResult") && !bundle.containsKey("intent")) {
                if (bundle.getBoolean("booleanResult")) {
                    BAccountManagerService.this.removeAccountInternal(this.mAccounts, this.mAccount);
                }
                IAccountManagerResponse responseAndClose = getResponseAndClose();
                if (responseAndClose != null) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onResult() on response " + responseAndClose);
                    }
                    try {
                        responseAndClose.onResult(bundle);
                    } catch (RemoteException e4) {
                        Slog.e(BAccountManagerService.TAG, "Error calling onResult()", e4);
                    }
                }
            }
            super.onResult(bundle);
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
        public void run() {
            this.mAuthenticator.getAccountRemovalAllowed(this, this.mAccount);
        }

        @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
        public String toDebugString(long j4) {
            return super.toDebugString(j4) + ", removeAccount, account " + this.mAccount;
        }
    }

    public abstract class Session extends IAccountAuthenticatorResponse.Stub implements IBinder.DeathRecipient, ServiceConnection {
        final String mAccountName;
        final String mAccountType;
        protected final BUserAccounts mAccounts;
        final boolean mAuthDetailsRequired;
        IAccountAuthenticator mAuthenticator;
        final long mCreationTime;
        final boolean mExpectActivityLaunch;
        private int mNumErrors;
        private int mNumRequestContinued;
        public int mNumResults;
        IAccountManagerResponse mResponse;
        private final boolean mStripAuthTokenFromResult;
        final boolean mUpdateLastAuthenticatedTime;

        public Session(BAccountManagerService bAccountManagerService, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z3, boolean z4, String str2, boolean z5) {
            this(bUserAccounts, iAccountManagerResponse, str, z3, z4, str2, z5, false);
        }

        private boolean bindToAuthenticator(String str) {
            AuthenticatorInfo authenticatorInfo = BAccountManagerService.this.mAuthenticatorCache.authenticators.get(str);
            if (authenticatorInfo == null) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "there is no authenticator for " + str + ", bailing out");
                }
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.accounts.AccountAuthenticator");
            ServiceInfo serviceInfo = authenticatorInfo.serviceInfo;
            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
            intent.setComponent(componentName);
            intent.putExtra("_B_|_UserId", this.mAccounts.userId);
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "performing bindService to " + componentName);
            }
            if (BAccountManagerService.this.mContext.bindService(intent, this, 1)) {
                return true;
            }
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "bindService to " + componentName + " failed");
            }
            return false;
        }

        private void close() {
            synchronized (BAccountManagerService.this.mSessions) {
                try {
                    if (BAccountManagerService.this.mSessions.remove(toString()) == null) {
                        return;
                    }
                    IAccountManagerResponse iAccountManagerResponse = this.mResponse;
                    if (iAccountManagerResponse != null) {
                        iAccountManagerResponse.asBinder().unlinkToDeath(this, 0);
                        this.mResponse = null;
                    }
                    cancelTimeout();
                    unbind();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void unbind() {
            if (this.mAuthenticator != null) {
                this.mAuthenticator = null;
                BAccountManagerService.this.mContext.unbindService(this);
            }
        }

        public void bind() {
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "initiating bind to authenticator type " + this.mAccountType);
            }
            if (bindToAuthenticator(this.mAccountType)) {
                return;
            }
            Log.d(BAccountManagerService.TAG, "bind attempt failed for " + toDebugString());
            onError(1, "bind failure");
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.mResponse = null;
            close();
        }

        public void cancelTimeout() {
            BAccountManagerService.this.mHandler.removeMessages(3, this);
        }

        public boolean checkKeyIntent(int i4, Intent intent) {
            if (intent.getClipData() == null) {
                intent.setClipData(ClipData.newPlainText(null, null));
            }
            intent.setFlags(intent.getFlags() & (-196));
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                if (BAccountManagerService.this.mPms.resolveActivity(intent, 0, null, this.mAccounts.userId) == null) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    return false;
                }
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                return true;
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th;
            }
        }

        public IAccountManagerResponse getResponseAndClose() {
            IAccountManagerResponse iAccountManagerResponse = this.mResponse;
            if (iAccountManagerResponse == null) {
                return null;
            }
            close();
            return iAccountManagerResponse;
        }

        public void onError(int i4, String str) {
            this.mNumErrors++;
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose == null) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "Session.onError: already closed");
                    return;
                }
                return;
            }
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onError() on response " + responseAndClose);
            }
            try {
                responseAndClose.onError(i4, str);
            } catch (RemoteException e4) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "Session.onError: caught RemoteException while responding", e4);
                }
            }
        }

        @Override // android.accounts.IAccountAuthenticatorResponse
        public void onRequestContinued() {
            this.mNumRequestContinued++;
        }

        public void onResult(Bundle bundle) {
            Intent intent;
            boolean z3 = true;
            this.mNumResults++;
            if (bundle != null) {
                boolean z4 = bundle.getBoolean("booleanResult", false);
                boolean z5 = bundle.containsKey("authAccount") && bundle.containsKey("accountType");
                if (!this.mUpdateLastAuthenticatedTime || (!z4 && !z5)) {
                    z3 = false;
                }
                if (z3 || this.mAuthDetailsRequired) {
                    boolean zIsAccountPresentForCaller = BAccountManagerService.this.isAccountPresentForCaller(this.mAccountName, this.mAccountType, this.mAccounts.userId);
                    if (z3 && zIsAccountPresentForCaller) {
                        BAccountManagerService.this.updateLastAuthenticatedTime(this.mAccounts, new Account(this.mAccountName, this.mAccountType));
                    }
                    if (this.mAuthDetailsRequired) {
                        bundle.putLong(AccountManagerCompat.KEY_LAST_AUTHENTICATED_TIME, zIsAccountPresentForCaller ? this.mAccounts.findAccountLastAuthenticatedTime(new Account(this.mAccountName, this.mAccountType)) : -1L);
                    }
                }
            }
            if (bundle != null) {
                intent = (Intent) bundle.getParcelable("intent");
                if (intent != null && !checkKeyIntent(Binder.getCallingUid(), intent)) {
                    onError(5, "invalid intent in bundle returned");
                    return;
                }
            } else {
                intent = null;
            }
            if (bundle != null && !TextUtils.isEmpty(bundle.getString("authtoken"))) {
                String string = bundle.getString("authAccount");
                String string2 = bundle.getString("accountType");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    new Account(string, string2);
                }
            }
            IAccountManagerResponse responseAndClose = (this.mExpectActivityLaunch && bundle != null && bundle.containsKey("intent")) ? this.mResponse : getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    if (bundle == null) {
                        if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                            Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onError() on response " + responseAndClose);
                        }
                        responseAndClose.onError(5, "null bundle returned");
                        return;
                    }
                    if (this.mStripAuthTokenFromResult) {
                        bundle.remove("authtoken");
                    }
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onResult() on response " + responseAndClose);
                    }
                    if (bundle.getInt("errorCode", -1) <= 0 || intent != null) {
                        responseAndClose.onResult(bundle);
                    } else {
                        responseAndClose.onError(bundle.getInt("errorCode"), bundle.getString("errorMessage"));
                    }
                } catch (RemoteException e4) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "failure while notifying response", e4);
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.mAuthenticator = IAccountAuthenticator.Stub.asInterface(iBinder);
            try {
                run();
            } catch (RemoteException unused) {
                onError(1, "remote exception");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.mAuthenticator = null;
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    responseAndClose.onError(1, "disconnected");
                } catch (RemoteException e4) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "Session.onServiceDisconnected: caught RemoteException while responding", e4);
                    }
                }
            }
        }

        public void onTimedOut() {
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    responseAndClose.onError(1, "timeout");
                } catch (RemoteException e4) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "Session.onTimedOut: caught RemoteException while responding", e4);
                    }
                }
            }
        }

        public abstract void run();

        public String toDebugString() {
            return toDebugString(SystemClock.elapsedRealtime());
        }

        public Session(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z3, boolean z4, String str2, boolean z5, boolean z6) {
            this.mNumResults = 0;
            this.mNumRequestContinued = 0;
            this.mNumErrors = 0;
            this.mAuthenticator = null;
            if (str == null) {
                throw new IllegalArgumentException("accountType is null");
            }
            this.mAccounts = bUserAccounts;
            this.mStripAuthTokenFromResult = z4;
            this.mResponse = iAccountManagerResponse;
            this.mAccountType = str;
            this.mExpectActivityLaunch = z3;
            this.mCreationTime = SystemClock.elapsedRealtime();
            this.mAccountName = str2;
            this.mAuthDetailsRequired = z5;
            this.mUpdateLastAuthenticatedTime = z6;
            synchronized (BAccountManagerService.this.mSessions) {
                BAccountManagerService.this.mSessions.put(toString(), this);
            }
            if (iAccountManagerResponse != null) {
                try {
                    iAccountManagerResponse.asBinder().linkToDeath(this, 0);
                } catch (RemoteException unused) {
                    this.mResponse = null;
                    binderDied();
                }
            }
        }

        public String toDebugString(long j4) {
            StringBuilder sb = new StringBuilder("Session: expectLaunch ");
            sb.append(this.mExpectActivityLaunch);
            sb.append(", connected ");
            sb.append(this.mAuthenticator != null);
            sb.append(", stats (");
            sb.append(this.mNumResults);
            sb.append("/");
            sb.append(this.mNumRequestContinued);
            sb.append("/");
            sb.append(this.mNumErrors);
            sb.append("), lifetime ");
            sb.append((j4 - this.mCreationTime) / 1000.0d);
            return sb.toString();
        }
    }

    private boolean addAccountInternal(BUserAccounts bUserAccounts, Account account, String str, Bundle bundle, Map<String, Integer> map) {
        if (bUserAccounts == null) {
            bUserAccounts = new BUserAccounts();
        }
        synchronized (bUserAccounts.lock) {
            try {
                if (bUserAccounts.getAccount(account) != null) {
                    Slog.d(TAG, "skipping since insertExtra failed for key " + account);
                    return false;
                }
                BAccount bAccountAddAccount = bUserAccounts.addAccount(account);
                bAccountAddAccount.password = str;
                if (bundle != null) {
                    for (String str2 : bundle.keySet()) {
                        bAccountAddAccount.insertExtra(str2, bundle.getString(str2));
                    }
                }
                if (map != null) {
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        setAccountVisibility(account, entry.getKey(), entry.getValue().intValue(), bUserAccounts);
                    }
                }
                saveAllAccounts();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeCloningAccount(IAccountManagerResponse iAccountManagerResponse, final Bundle bundle, final Account account, BUserAccounts bUserAccounts, final int i4) {
        new Session(bUserAccounts, iAccountManagerResponse, account.type, false, false, account.name, false) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.8
            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onError(int i5, String str) {
                super.onError(i5, str);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onResult(Bundle bundle2) {
                super.onResult(bundle2);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public void run() {
                BAccountManagerService bAccountManagerService = BAccountManagerService.this;
                for (Account account2 : bAccountManagerService.getAccounts(i4, bAccountManagerService.mContext.getPackageName())) {
                    if (account2.equals(account)) {
                        this.mAuthenticator.addAccountFromCredentials(this, account, bundle);
                        return;
                    }
                }
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public String toDebugString(long j4) {
                return super.toDebugString(j4) + ", getAccountCredentialsForClone, " + account.type;
            }
        }.bind();
    }

    private Account[] filterAccounts(BUserAccounts bUserAccounts, Account[] accountArr, String str, boolean z3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Account account : accountArr) {
            int iIntValue = resolveAccountVisibility(account, str, bUserAccounts).intValue();
            if (iIntValue == 1 || iIntValue == 2 || (z3 && iIntValue == 4)) {
                linkedHashMap.put(account, Integer.valueOf(iIntValue));
            }
        }
        return (Account[]) linkedHashMap.keySet().toArray(new Account[0]);
    }

    private void generateServicesMap(List<ResolveInfo> list, Map<String, AuthenticatorInfo> map, RegisteredServicesParser registeredServicesParser) {
        int next;
        AuthenticatorDescription authenticatorDescription;
        for (ResolveInfo resolveInfo : list) {
            XmlResourceParser parser = registeredServicesParser.getParser(this.mContext, resolveInfo.serviceInfo, "android.accounts.AccountAuthenticator");
            if (parser != null) {
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(parser);
                    do {
                        next = parser.next();
                        if (next == 1) {
                            break;
                        }
                    } while (next != 2);
                    if ("account-authenticator".equals(parser.getName()) && (authenticatorDescription = parseAuthenticatorDescription(registeredServicesParser.getResources(this.mContext, resolveInfo.serviceInfo.applicationInfo), resolveInfo.serviceInfo.packageName, attributeSetAsAttributeSet)) != null) {
                        map.put(authenticatorDescription.type, new AuthenticatorInfo(authenticatorDescription, resolveInfo.serviceInfo));
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    public static BAccountManagerService get() {
        return sService;
    }

    private int getAccountVisibilityFromCache(Account account, String str, BUserAccounts bUserAccounts) {
        int iIntValue;
        synchronized (bUserAccounts.lock) {
            try {
                Integer num = getPackagesAndVisibilityForAccountLocked(account, bUserAccounts).get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    private String getCallingPackageName() {
        int callingPid = Binder.getCallingPid();
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(callingPid);
        if (processRecordFindProcessByPid != null) {
            return processRecordFindProcessByPid.getPackageName();
        }
        throw new IllegalArgumentException(x.f("ProcessRecord is null, PID: ", callingPid));
    }

    private Map<String, Integer> getPackagesAndVisibilityForAccountLocked(Account account, BUserAccounts bUserAccounts) {
        return bUserAccounts.getVisibility(account);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGetAccountsResult(IAccountManagerResponse iAccountManagerResponse, Account[] accountArr, String str, int i4) {
        if (needToStartChooseAccountActivity(accountArr, str, i4)) {
            return;
        }
        if (accountArr.length != 1) {
            onResult(iAccountManagerResponse, new Bundle());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("authAccount", accountArr[0].name);
        bundle.putString("accountType", accountArr[0].type);
        onResult(iAccountManagerResponse, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAccountPresentForCaller(String str, String str2, int i4) {
        BUserAccounts userAccounts = getUserAccounts(i4);
        return (userAccounts == null || userAccounts.getAccount(new Account(str, str2)) == null) ? false : true;
    }

    private void loadAccounts() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e4;
        Parcel parcelObtain = Parcel.obtain();
        try {
            if (!BEnvironment.getAccountsConf().exists()) {
                parcelObtain.recycle();
                CloseUtils.close(null);
                return;
            }
            fileInputStream = new FileInputStream(BEnvironment.getAccountsConf());
            try {
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                    parcelObtain.setDataPosition(0);
                    HashMap hashMap = parcelObtain.readHashMap(BUserAccounts.class.getClassLoader());
                    if (hashMap == null) {
                        parcelObtain.recycle();
                        CloseUtils.close(fileInputStream);
                        return;
                    }
                    synchronized (this.mUserAccountsMap) {
                        try {
                            this.mUserAccountsMap.clear();
                            for (Integer num : hashMap.keySet()) {
                                this.mUserAccountsMap.put(num, (BUserAccounts) hashMap.get(num));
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
                    e4.printStackTrace();
                    parcelObtain.recycle();
                    CloseUtils.close(fileInputStream);
                }
            } catch (Throwable th3) {
                th = th3;
            }
            th = th3;
            parcelObtain.recycle();
            CloseUtils.close(fileInputStream);
            throw th;
        } catch (Exception e6) {
            fileInputStream = null;
            e4 = e6;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
        e4.printStackTrace();
        parcelObtain.recycle();
        CloseUtils.close(fileInputStream);
    }

    private boolean needToStartChooseAccountActivity(Account[] accountArr, String str, int i4) {
        if (accountArr.length < 1) {
            return false;
        }
        return accountArr.length > 1 || resolveAccountVisibility(accountArr[0], str, getUserAccounts(i4)).intValue() == 4;
    }

    private void onResult(IAccountManagerResponse iAccountManagerResponse, Bundle bundle) {
        if (bundle == null) {
            Log.e(TAG, "the result is unexpectedly null", new Exception());
        }
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, getClass().getSimpleName() + " calling onResult() on response " + iAccountManagerResponse);
        }
        try {
            iAccountManagerResponse.onResult(bundle);
        } catch (RemoteException e4) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "failure while notifying response", e4);
            }
        }
    }

    private static AuthenticatorDescription parseAuthenticatorDescription(Resources resources, String str, AttributeSet attributeSet) {
        RstyleableStatic rstyleableStatic = BRRstyleable.get();
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, rstyleableStatic.AccountAuthenticator());
        try {
            String string = typedArrayObtainAttributes.getString(rstyleableStatic.AccountAuthenticator_accountType().intValue());
            int resourceId = typedArrayObtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_label().intValue(), 0);
            int resourceId2 = typedArrayObtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_icon().intValue(), 0);
            int resourceId3 = typedArrayObtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_smallIcon().intValue(), 0);
            int resourceId4 = typedArrayObtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_accountPreferences().intValue(), 0);
            boolean z3 = typedArrayObtainAttributes.getBoolean(rstyleableStatic.AccountAuthenticator_customTokens().intValue(), false);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new AuthenticatorDescription(string, str, resourceId, resourceId2, resourceId3, resourceId4, z3);
        } finally {
            typedArrayObtainAttributes.recycle();
        }
    }

    private String readUserDataInternal(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            str2 = bUserAccounts.getAccountUserData(account).get(str);
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeAccountInternal(BUserAccounts bUserAccounts, Account account) {
        boolean zDelAccount;
        synchronized (bUserAccounts.lock) {
            try {
                zDelAccount = bUserAccounts.delAccount(account);
                if (zDelAccount) {
                    saveAllAccounts();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zDelAccount;
    }

    private Integer resolveAccountVisibility(Account account, String str, BUserAccounts bUserAccounts) {
        int accountVisibilityFromCache;
        if (bUserAccounts == null || bUserAccounts.getAccount(account) == null || (accountVisibilityFromCache = getAccountVisibilityFromCache(account, str, bUserAccounts)) == 0) {
            return 3;
        }
        return Integer.valueOf(accountVisibilityFromCache);
    }

    private void saveAllAccounts() {
        synchronized (this.mUserAccountsMap) {
            Parcel parcelObtain = Parcel.obtain();
            c cVar = new c(BEnvironment.getAccountsConf());
            try {
                parcelObtain.writeMap(this.mUserAccountsMap);
                FileOutputStream fileOutputStreamA = null;
                try {
                    try {
                        fileOutputStreamA = cVar.A();
                        FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamA);
                        cVar.g(fileOutputStreamA);
                        CloseUtils.close(fileOutputStreamA);
                    } catch (Throwable th) {
                        CloseUtils.close(fileOutputStreamA);
                        throw th;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                    cVar.f(fileOutputStreamA);
                    CloseUtils.close(fileOutputStreamA);
                }
                parcelObtain.recycle();
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateLastAuthenticatedTime(BUserAccounts bUserAccounts, Account account) {
        bUserAccounts.updateLastAuthenticatedTime(account);
        return true;
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public boolean accountAuthenticated(Account account, int i4) {
        Objects.requireNonNull(account, "account cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (userAccounts == null) {
            return false;
        }
        return updateLastAuthenticatedTime(userAccounts, account);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void addAccount(IAccountManagerResponse iAccountManagerResponse, final String str, final String str2, final String[] strArr, boolean z3, Bundle bundle, int i4) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        final Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        new Session(getUserAccounts(i4), iAccountManagerResponse, str, z3, true, null, false, true) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.4
            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public void run() {
                this.mAuthenticator.addAccount(this, this.mAccountType, str2, strArr, bundle2);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public String toDebugString(long j4) {
                return super.toDebugString(j4) + ", addAccount, accountType " + str + ", requiredFeatures " + Arrays.toString(strArr);
            }
        }.bind();
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z3, Bundle bundle, int i4) {
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i4) {
        return addAccountExplicitlyWithVisibility(account, str, bundle, null, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i4) {
        return addAccountInternal(getUserAccounts(i4), account, str, bundle, map);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void clearPassword(Account account, int i4) {
        setPassword(account, null, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z3, int i4) {
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void copyAccountToUser(final IAccountManagerResponse iAccountManagerResponse, final Account account, final int i4, int i5) {
        BUserAccounts userAccounts = getUserAccounts(i4);
        final BUserAccounts userAccounts2 = getUserAccounts(i5);
        if (userAccounts != null && userAccounts2 != null) {
            Slog.d(TAG, "Copying account " + account.toString() + " from user " + i4 + " to user " + i5);
            new Session(userAccounts, iAccountManagerResponse, account.type, false, false, account.name, false) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.2
                @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
                public void onResult(Bundle bundle) {
                    if (bundle == null || !bundle.getBoolean("booleanResult", false)) {
                        super.onResult(bundle);
                    } else {
                        BAccountManagerService.this.completeCloningAccount(iAccountManagerResponse, bundle, account, userAccounts2, i4);
                    }
                }

                @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
                public void run() {
                    this.mAuthenticator.getAccountCredentialsForCloning(this, account);
                }

                @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
                public String toDebugString(long j4) {
                    return super.toDebugString(j4) + ", getAccountCredentialsForClone, " + account.type;
                }
            }.bind();
            return;
        }
        if (iAccountManagerResponse != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", false);
            try {
                iAccountManagerResponse.onResult(bundle);
            } catch (RemoteException e4) {
                Slog.w(TAG, "Failed to report error back to the client." + e4);
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void editProperties(IAccountManagerResponse iAccountManagerResponse, final String str, boolean z3, int i4) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        new Session(getUserAccounts(i4), iAccountManagerResponse, str, z3, true, null, false) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.6
            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public void run() {
                this.mAuthenticator.editProperties(this, this.mAccountType);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public String toDebugString(long j4) {
                return super.toDebugString(j4) + ", editProperties, accountType " + str;
            }
        }.bind();
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void getAccountByTypeAndFeatures(final IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, final int i4) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        final String callingPackageName = getCallingPackageName();
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (ArrayUtils.isEmpty(strArr)) {
            handleGetAccountsResult(iAccountManagerResponse, getAccountsFromCache(userAccounts, str, callingPackageName, true), callingPackageName, i4);
        } else {
            new GetAccountsByTypeAndFeatureSession(userAccounts, new IAccountManagerResponse.Stub() { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.1
                @Override // android.accounts.IAccountManagerResponse
                public void onError(int i5, String str2) {
                }

                @Override // android.accounts.IAccountManagerResponse
                public void onResult(Bundle bundle) {
                    Parcelable[] parcelableArray = bundle.getParcelableArray("accounts");
                    Account[] accountArr = new Account[parcelableArray.length];
                    for (int i5 = 0; i5 < parcelableArray.length; i5++) {
                        accountArr[i5] = (Account) parcelableArray[i5];
                    }
                    BAccountManagerService.this.handleGetAccountsResult(iAccountManagerResponse, accountArr, callingPackageName, i4);
                }
            }, str, strArr, i4, callingPackageName, true).bind();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public int getAccountVisibility(Account account, String str, int i4) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i4);
        if ("android:accounts:key_legacy_visible".equals(str)) {
            int accountVisibilityFromCache = getAccountVisibilityFromCache(account, str, userAccounts);
            if (accountVisibilityFromCache != 0) {
                return accountVisibilityFromCache;
            }
            return 2;
        }
        if (!"android:accounts:key_legacy_not_visible".equals(str)) {
            return resolveAccountVisibility(account, str, userAccounts).intValue();
        }
        int accountVisibilityFromCache2 = getAccountVisibilityFromCache(account, str, userAccounts);
        if (accountVisibilityFromCache2 != 0) {
            return accountVisibilityFromCache2;
        }
        return 4;
    }

    public Account[] getAccounts(int i4, String str) {
        return (Account[]) getUserAccounts(i4).accounts.toArray(new Account[0]);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public Map getAccountsAndVisibilityForPackage(String str, String str2, int i4) {
        Integer num;
        HashMap map = new HashMap();
        BUserAccounts userAccounts = getUserAccounts(i4);
        synchronized (userAccounts.lock) {
            try {
                for (BAccount bAccount : userAccounts.accounts) {
                    if (bAccount.account.type.equals(str2) && (num = userAccounts.getVisibility(bAccount.account).get(str)) != null) {
                        map.put(bAccount.account, num);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsAsUser(String str, int i4) {
        BUserAccounts userAccounts = getUserAccounts(i4);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            try {
                for (BAccount bAccount : userAccounts.accounts) {
                    if (bAccount.account.type.equals(str)) {
                        arrayList.add(bAccount.account);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i4) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        String callingPackageName = getCallingPackageName();
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (strArr != null && strArr.length != 0) {
            new GetAccountsByTypeAndFeatureSession(userAccounts, iAccountManagerResponse, str, strArr, i4, callingPackageName, false).bind();
            return;
        }
        Account[] accountsFromCache = getAccountsFromCache(userAccounts, str, callingPackageName, false);
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("accounts", accountsFromCache);
        onResult(iAccountManagerResponse, bundle);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsByTypeForPackage(String str, String str2, int i4) {
        Integer num;
        BUserAccounts userAccounts = getUserAccounts(i4);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            try {
                for (BAccount bAccount : userAccounts.accounts) {
                    if (bAccount.account.type.equals(str) && (num = bAccount.visibility.get(str2)) != null && num.intValue() == 1) {
                        arrayList.add(bAccount.account);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsForPackage(String str, int i4, int i5) {
        BUserAccounts userAccounts = getUserAccounts(i5);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            try {
                for (BAccount bAccount : userAccounts.accounts) {
                    Integer num = bAccount.visibility.get(str);
                    if (num != null && num.intValue() == 1) {
                        arrayList.add(bAccount.account);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    public Account[] getAccountsFromCache(BUserAccounts bUserAccounts, String str, String str2, boolean z3) {
        Account[] accountsByType;
        if (str != null) {
            synchronized (bUserAccounts.lock) {
                accountsByType = bUserAccounts.getAccountsByType(str);
            }
            return accountsByType == null ? EMPTY_ACCOUNT_ARRAY : filterAccounts(bUserAccounts, (Account[]) Arrays.copyOf(accountsByType, accountsByType.length), str2, z3);
        }
        synchronized (this.mUserAccountsMap) {
            try {
                Iterator<BUserAccounts> it = this.mUserAccountsMap.values().iterator();
                int length = 0;
                while (it.hasNext()) {
                    length += it.next().toAccounts().length;
                }
                if (length == 0) {
                    return EMPTY_ACCOUNT_ARRAY;
                }
                Account[] accountArr = new Account[length];
                Iterator<BUserAccounts> it2 = this.mUserAccountsMap.values().iterator();
                int length2 = 0;
                while (it2.hasNext()) {
                    Account[] accounts = it2.next().toAccounts();
                    System.arraycopy(accounts, 0, accountArr, length2, accounts.length);
                    length2 += accounts.length;
                }
                return filterAccounts(bUserAccounts, accountArr, str2, z3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void getAuthToken(IAccountManagerResponse iAccountManagerResponse, final Account account, final String str, final boolean z3, boolean z4, final Bundle bundle, int i4) {
        String cachedTokenInternal;
        String authTokenInternal;
        g.a("response cannot be null", iAccountManagerResponse != null);
        try {
            if (account == null) {
                Slog.w(TAG, "getAuthToken called with null account");
                iAccountManagerResponse.onError(7, "account is null");
                return;
            }
            if (str == null) {
                Slog.w(TAG, "getAuthToken called with null authTokenType");
                iAccountManagerResponse.onError(7, "authTokenType is null");
                return;
            }
            BUserAccounts userAccounts = getUserAccounts(i4);
            AuthenticatorInfo authenticatorInfo = this.mAuthenticatorCache.authenticators.get(account.type);
            final boolean z5 = authenticatorInfo != null && authenticatorInfo.desc.customTokens;
            final String string = bundle.getString(AccountManagerCompat.KEY_ANDROID_PACKAGE_NAME);
            bundle.putInt("callerUid", Binder.getCallingUid());
            bundle.putInt("callerPid", Binder.getCallingPid());
            if (z3) {
                bundle.putBoolean(AccountManagerCompat.KEY_NOTIFY_ON_FAILURE, true);
            }
            if (!z5 && (authTokenInternal = readAuthTokenInternal(userAccounts, account, str)) != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("authtoken", authTokenInternal);
                bundle2.putString("authAccount", account.name);
                bundle2.putString("accountType", account.type);
                onResult(iAccountManagerResponse, bundle2);
                return;
            }
            if (!z5 || (cachedTokenInternal = readCachedTokenInternal(userAccounts, account, str, string)) == null) {
                new Session(userAccounts, iAccountManagerResponse, account.type, z4, false, account.name, false) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.3
                    @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
                    public void onResult(Bundle bundle3) {
                        if (bundle3 != null) {
                            String string2 = bundle3.getString("authtoken");
                            if (string2 != null) {
                                String string3 = bundle3.getString("authAccount");
                                String string4 = bundle3.getString("accountType");
                                if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string3)) {
                                    onError(5, "the type and name should not be empty");
                                    return;
                                }
                                Account account2 = new Account(string3, string4);
                                if (!z5) {
                                    BAccountManagerService.this.saveAuthTokenToDatabase(this.mAccounts, account2, str, string2);
                                }
                                long j4 = bundle3.getLong(AccountManagerCompat.KEY_CUSTOM_TOKEN_EXPIRY, 0L);
                                if (z5 && j4 > System.currentTimeMillis()) {
                                    BAccountManagerService.this.saveCachedToken(this.mAccounts, account, string, str, string2, j4);
                                }
                            }
                        }
                        super.onResult(bundle3);
                    }

                    @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
                    public void run() {
                        this.mAuthenticator.getAuthToken(this, account, str, bundle);
                    }

                    @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
                    public String toDebugString(long j4) {
                        Bundle bundle3 = bundle;
                        if (bundle3 != null) {
                            bundle3.keySet();
                        }
                        return super.toDebugString(j4) + ", getAuthToken, " + account.toString() + ", authTokenType " + str + ", loginOptions " + bundle + ", notifyOnAuthFailure " + z3;
                    }
                }.bind();
                return;
            }
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "getAuthToken: cache hit ofr custom token authenticator.");
            }
            Bundle bundle3 = new Bundle();
            bundle3.putString("authtoken", cachedTokenInternal);
            bundle3.putString("authAccount", account.name);
            bundle3.putString("accountType", account.type);
            onResult(iAccountManagerResponse, bundle3);
        } catch (RemoteException e4) {
            Slog.w(TAG, "Failed to report error back to the client." + e4);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, final String str, final String str2, int i4) {
        g.a("accountType cannot be null", str != null);
        g.a("authTokenType cannot be null", str2 != null);
        new Session(getUserAccounts(i4), iAccountManagerResponse, str, false, false, null, false) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.7
            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onResult(Bundle bundle) {
                if (bundle == null) {
                    super.onResult(bundle);
                    return;
                }
                String string = bundle.getString("authTokenLabelKey");
                Bundle bundle2 = new Bundle();
                bundle2.putString("authTokenLabelKey", string);
                super.onResult(bundle2);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public void run() {
                this.mAuthenticator.getAuthTokenLabel(this, str2);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public String toDebugString(long j4) {
                return super.toDebugString(j4) + ", getAuthTokenLabel, " + str + ", authTokenType " + str2;
            }
        }.bind();
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public AuthenticatorDescription[] getAuthenticatorTypes(int i4) {
        BUserAccounts userAccounts = getUserAccounts(i4);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            try {
                Iterator<BAccount> it = userAccounts.accounts.iterator();
                while (it.hasNext()) {
                    AuthenticatorInfo authenticatorInfo = this.mAuthenticatorCache.authenticators.get(it.next().account.type);
                    if (authenticatorInfo != null) {
                        arrayList.add(authenticatorInfo.desc);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (AuthenticatorDescription[]) arrayList.toArray(new AuthenticatorDescription[0]);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public Map getPackagesAndVisibilityForAccount(Account account, int i4) {
        return new HashMap();
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public String getPassword(Account account, int i4) {
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "getPassword: " + account + ", caller's uid " + Binder.getCallingUid() + ", pid " + Binder.getCallingPid());
        }
        if (account != null) {
            return readPasswordInternal(getUserAccounts(i4), account);
        }
        throw new IllegalArgumentException("account is null");
    }

    public BUserAccounts getUserAccounts(int i4) {
        BUserAccounts bUserAccounts;
        synchronized (this.mUserAccountsMap) {
            try {
                if (this.mUserAccountsMap.get(Integer.valueOf(i4)) == null) {
                    this.mUserAccountsMap.put(Integer.valueOf(i4), new BUserAccounts());
                }
                bUserAccounts = this.mUserAccountsMap.get(Integer.valueOf(i4));
            } catch (Throwable th) {
                throw th;
            }
        }
        return bUserAccounts;
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public String getUserData(Account account, String str, int i4) {
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, String.format("getUserData( account: %s, key: %s, callerUid: %s, pid: %s", account, str, Integer.valueOf(Binder.getCallingUid()), Integer.valueOf(Binder.getCallingPid())));
        }
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "key cannot be null");
        return readUserDataInternal(getUserAccounts(i4), account, str);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void invalidateAuthToken(String str, String str2, int i4) {
        BUserAccounts userAccounts = getUserAccounts(i4);
        synchronized (userAccounts.lock) {
            try {
                boolean z3 = false;
                for (BAccount bAccount : userAccounts.accounts) {
                    if (bAccount.account.type.equals(str)) {
                        bAccount.accountUserData.values().remove(str2);
                        z3 = true;
                    }
                }
                if (z3) {
                    saveAllAccounts();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.mTokenCaches) {
            try {
                Iterator<TokenCache> it = this.mTokenCaches.iterator();
                while (it.hasNext()) {
                    TokenCache next = it.next();
                    if (next.account.type.equals(str) && next.userId == i4 && next.authToken.equals(str2)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void loadAuthenticatorCache(String str) {
        this.mAuthenticatorCache.authenticators.clear();
        Intent intent = new Intent("android.accounts.AccountAuthenticator");
        if (str != null) {
            intent.setPackage(str);
        }
        generateServicesMap(this.mPms.queryIntentServices(intent, 128, -1), this.mAuthenticatorCache.authenticators, new RegisteredServicesParser());
    }

    @Override // top.niunaijun.blackbox.core.system.pm.PackageMonitor
    public void onPackageInstalled(String str, int i4) {
        loadAuthenticatorCache(str);
    }

    @Override // top.niunaijun.blackbox.core.system.pm.PackageMonitor
    public void onPackageUninstalled(String str, boolean z3, int i4) {
        loadAuthenticatorCache(null);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public String peekAuthToken(Account account, String str, int i4) {
        String str2;
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "authTokenType cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (userAccounts == null) {
            return null;
        }
        synchronized (userAccounts.lock) {
            str2 = userAccounts.getAuthToken(account).get(str);
        }
        return str2;
    }

    public String readAuthTokenInternal(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            str2 = bUserAccounts.getAuthToken(account).get(str);
        }
        return str2;
    }

    public String readCachedTokenInternal(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.mTokenCaches) {
            try {
                Iterator<TokenCache> it = this.mTokenCaches.iterator();
                while (it.hasNext()) {
                    TokenCache next = it.next();
                    if (next.userId == bUserAccounts.userId && next.account.equals(account) && next.authTokenType.equals(str) && next.packageName.equals(str2)) {
                        if (next.expiryEpochMillis > jCurrentTimeMillis) {
                            return next.authToken;
                        }
                        it.remove();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String readPasswordInternal(BUserAccounts bUserAccounts, Account account) {
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            try {
                BAccount account2 = bUserAccounts.getAccount(account);
                if (account2 == null) {
                    return null;
                }
                return account2.password;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void registerAccountListener(String[] strArr, String str, int i4) {
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z3, int i4) {
        g.a("account cannot be null", account != null);
        g.a("response cannot be null", iAccountManagerResponse != null);
        new RemoveAccountSession(getUserAccounts(i4), iAccountManagerResponse, account, z3).bind();
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public boolean removeAccountExplicitly(Account account, int i4) {
        int callingUid = Binder.getCallingUid();
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "removeAccountExplicitly: " + account + ", caller's uid " + callingUid + ", pid " + Binder.getCallingPid());
        }
        if (account != null) {
            return removeAccountInternal(getUserAccounts(i4), account);
        }
        Log.e(TAG, "account is null");
        return false;
    }

    public void saveAuthTokenToDatabase(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        if (bUserAccounts == null) {
            return;
        }
        synchronized (bUserAccounts.lock) {
            bUserAccounts.getAuthToken(account).put(str, str2);
            saveAllAccounts();
        }
    }

    public void saveCachedToken(BUserAccounts bUserAccounts, Account account, String str, String str2, String str3, long j4) {
        if (account == null || str2 == null || str == null) {
            return;
        }
        TokenCache tokenCache = new TokenCache(bUserAccounts.userId, account, str, str2, str3, j4);
        synchronized (this.mTokenCaches) {
            this.mTokenCaches.add(tokenCache);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public boolean setAccountVisibility(Account account, String str, int i4, int i5) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i5);
        if (userAccounts == null) {
            return false;
        }
        return setAccountVisibility(account, str, i4, userAccounts);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void setAuthToken(Account account, String str, String str2, int i4) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "authTokenType cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            userAccounts.getAuthToken(account).put(str, str2);
            saveAllAccounts();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void setPassword(Account account, String str, int i4) {
        Objects.requireNonNull(account, "account cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            BAccount account2 = userAccounts.getAccount(account);
            account2.password = str;
            account2.authTokens.clear();
            saveAllAccounts();
        }
        synchronized (this.mTokenCaches) {
            try {
                Iterator<TokenCache> it = this.mTokenCaches.iterator();
                while (it.hasNext()) {
                    TokenCache next = it.next();
                    if (next.account.equals(account) && next.userId == i4) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void setUserData(Account account, String str, String str2, int i4) {
        if (str == null) {
            throw new IllegalArgumentException("key is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        BUserAccounts userAccounts = getUserAccounts(i4);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            userAccounts.getAccountUserData(account).put(str, str2);
            saveAllAccounts();
        }
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() throws Throwable {
        loadAccounts();
        loadAuthenticatorCache(null);
        this.mPms.addPackageMonitor(this);
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void unregisterAccountListener(String[] strArr, String str, int i4) {
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void updateAppPermission(Account account, String str, int i4, boolean z3) {
    }

    @Override // top.niunaijun.blackbox.core.system.accounts.IBAccountManagerService
    public void updateCredentials(IAccountManagerResponse iAccountManagerResponse, final Account account, final String str, boolean z3, final Bundle bundle, int i4) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        Binder.clearCallingIdentity();
        new Session(getUserAccounts(i4), iAccountManagerResponse, account.type, z3, true, account.name, false, true) { // from class: top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.5
            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public void run() {
                this.mAuthenticator.updateCredentials(this, account, str, bundle);
            }

            @Override // top.niunaijun.blackbox.core.system.accounts.BAccountManagerService.Session
            public String toDebugString(long j4) {
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    bundle2.keySet();
                }
                return super.toDebugString(j4) + ", updateCredentials, " + account.toString() + ", authTokenType " + str + ", loginOptions " + bundle;
            }
        }.bind();
    }

    private boolean setAccountVisibility(Account account, String str, int i4, BUserAccounts bUserAccounts) {
        synchronized (bUserAccounts.lock) {
            try {
                BAccount account2 = bUserAccounts.getAccount(account);
                if (account2 == null) {
                    return false;
                }
                account2.visibility.put(str, Integer.valueOf(i4));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
