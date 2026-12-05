package app.hushmessenger.extension;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MessengerSignature {
    private static final String CERTIFICATE = "MIICaDCCAdECBEqcRhAwDQYJKoZIhvcNAQEEBQAwejELMAkGA1UEBhMCVVMxCzAJBgNVBAgTAkNBMRIwEAYDVQQHEwlQYWxvIEFsdG8xGDAWBgNVBAoTD0ZhY2Vib29rIE1vYmlsZTERMA8GA1UECxMIRmFjZWJvb2sxHTAbBgNVBAMTFEZhY2Vib29rIENvcnBvcmF0aW9uMCAXDTA5MDgzMTIxNTIxNloYDzIwNTAwOTI1MjE1MjE2WjB6MQswCQYDVQQGEwJVUzELMAkGA1UECBMCQ0ExEjAQBgNVBAcTCVBhbG8gQWx0bzEYMBYGA1UEChMPRmFjZWJvb2sgTW9iaWxlMREwDwYDVQQLEwhGYWNlYm9vazEdMBsGA1UEAxMURmFjZWJvb2sgQ29ycG9yYXRpb24wgZ8wDQYJKoZIhvcNAQEBBQADgY0AMIGJAoGBAMIH1R3464yX2TugyMEALJKPqwDcG0L8peZumcwwI+0tIU2CK8WejjXdz19Ex66K3lDX4MQ09QDmwTH0ooNPmH/EZAYRXeIBjruw1aPCYb2XWBzP73avxxNabVnohV7NfqzI+HN+eUxgp2HFNrcrEfrI5gP12hotVKoQO4oTwNvBAgMBAAEwDQYJKoZIhvcNAQEEBQADgYEAXum+i8uyUGSNO3QSkKgqHJ3C52oK8vIijx2fnEAHUpxEanAXXFqQDVFBgShm20a+ZVniFBYWSDmYIR9KZzFJ+yIyoQ0kdmOyapAx4V+EvBx00UH/mKAtdvhbLIqyVxtkabIy2Odop/fKBPer5Kd1YVkWwHlAZWtYcXRXtCvZKKI=";
    static final int ERROR = 4;
    static final String FACEBOOK = "com.facebook.katana";
    static final int META_SIGNED_BUILD = 2;
    static final int NOT_FAMILY = 3;
    static final String PACKAGE = "com.facebook.orca";
    static final int SIGNER_DIFFERS = 1;
    static final int TRUSTED = 0;
    private static volatile List<Signature> original;
    static volatile String ownPackage;
    static volatile Set<String> ownSigners;
    static final Set<String> META_SIGNERS = Collections.unmodifiableSet(new HashSet(Arrays.asList("e3f9e1e0cf99d0e56a055ba65e241b3399f7cea524326b0cdd6ec1327ed0fdc1", "911d604446084ca7f4760b775bfc160fa8702441240a7258645d7a72c4312d27")));
    static final String[] CALLER_OUTCOMES = {"trusted", "signer_differs", "meta_signed_build", "not_family", "error"};
    static final AtomicIntegerArray callerCounts = new AtomicIntegerArray(CALLER_OUTCOMES.length);

    private MessengerSignature() {
    }

    public static List<Signature> originalSigners(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return null;
        }
        if (ownPackage().equals(packageInfo.packageName)) {
            return original();
        }
        if (FACEBOOK.equals(packageInfo.packageName) && isSameKeyCaller(packageInfo)) {
            return original();
        }
        return null;
    }

    public static Signature[] fbnsSigners(PackageInfo packageInfo, Signature[] signatureArr) {
        if (packageInfo == null || !ownPackage().equals(packageInfo.packageName)) {
            return signatureArr;
        }
        return (Signature[]) original().toArray(new Signature[0]);
    }

    private static List<Signature> original() {
        List<Signature> list = original;
        if (list == null) {
            List<Signature> listSingletonList = Collections.singletonList(new Signature(Base64.decode(CERTIFICATE, 0)));
            original = listSingletonList;
            return listSingletonList;
        }
        return list;
    }

    static boolean isSameKeyCaller(PackageInfo packageInfo) {
        int callingUid = Binder.getCallingUid();
        if (callingUid == Process.myUid() || packageInfo.applicationInfo == null || packageInfo.applicationInfo.uid != callingUid) {
            return false;
        }
        try {
            Context contextProcessApplication = Settings.appContext;
            if (contextProcessApplication == null) {
                contextProcessApplication = processApplication();
            }
            if (contextProcessApplication == null) {
                return outcome(ERROR);
            }
            PackageManager packageManager = contextProcessApplication.getPackageManager();
            String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
            if (packagesForUid != null && packagesForUid.length != 0) {
                for (String str : packagesForUid) {
                    if (!FACEBOOK.equals(str)) {
                        return outcome(NOT_FAMILY);
                    }
                }
                Set<String> setCurrentSigners = ownSigners;
                if (setCurrentSigners == null) {
                    setCurrentSigners = currentSigners(packageManager, contextProcessApplication.getPackageName());
                    if (setCurrentSigners.isEmpty()) {
                        return outcome(ERROR);
                    }
                    ownSigners = setCurrentSigners;
                }
                if (Collections.disjoint(setCurrentSigners, META_SIGNERS)) {
                    return !setCurrentSigners.equals(currentSigners(packageManager, FACEBOOK)) ? outcome(1) : outcome(0);
                }
                return outcome(2);
            }
            return outcome(NOT_FAMILY);
        } catch (Throwable th) {
            Log.e("MessengerLM", "Can't check the calling Facebook's signer", th);
            return outcome(ERROR);
        }
    }

    static String ownPackage() {
        String packageName = ownPackage;
        if (packageName != null) {
            return packageName;
        }
        String processName = Application.getProcessName();
        if (processName != null && !processName.isEmpty()) {
            int iIndexOf = processName.indexOf(58);
            packageName = iIndexOf < 0 ? processName : processName.substring(0, iIndexOf);
        } else {
            Context contextProcessApplication = Settings.appContext;
            if (contextProcessApplication == null) {
                contextProcessApplication = processApplication();
            }
            if (contextProcessApplication != null) {
                packageName = contextProcessApplication.getPackageName();
            }
        }
        if (packageName == null || packageName.isEmpty()) {
            return PACKAGE;
        }
        ownPackage = packageName;
        return packageName;
    }

    private static Context processApplication() {
        try {
            return (Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    private static boolean outcome(int i) {
        if (callerCounts.incrementAndGet(i) == 1) {
            Log.i("MessengerLM", "Facebook caller check: " + CALLER_OUTCOMES[i]);
        }
        return i == 0;
    }

    static Set<String> currentSigners(PackageManager packageManager, String str) throws Exception {
        SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
        Signature[] apkContentsSigners = signingInfo == null ? null : signingInfo.getApkContentsSigners();
        HashSet hashSet = new HashSet();
        if (apkContentsSigners == null) {
            return hashSet;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        for (Signature signature : apkContentsSigners) {
            if (signature != null) {
                StringBuilder sb = new StringBuilder();
                for (byte b : messageDigest.digest(signature.toByteArray())) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                hashSet.add(sb.toString());
            }
        }
        return hashSet;
    }

    static String callerSummary() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CALLER_OUTCOMES.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(CALLER_OUTCOMES[i]).append('=').append(callerCounts.get(i));
        }
        return sb.toString();
    }
}
