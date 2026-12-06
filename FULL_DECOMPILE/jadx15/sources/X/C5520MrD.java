package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.quizstate.host.StudyQuizArgs;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5520MrD implements ViewModelProvider.Factory {
    public Context A00;
    public InterfaceC6672NQs A01;
    public StudyQuizArgs A02;
    public InterfaceC6707NSb A03;
    public N5W A04;

    public static final String A00(C4853Mck c4853Mck) {
        String str;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator it = c4853Mck.A01.iterator();
        while (it.hasNext()) {
            AbstractC1605L6y.A0D(linkedHashMapA13, it);
        }
        StringBuilder sbA0q = 001.A0q();
        int i = 0;
        while (true) {
            str = c4853Mck.A00;
            if (i >= str.length()) {
                break;
            }
            Iterator it2 = linkedHashMapA13.keySet().iterator();
            String str2 = "";
            int length = -1;
            int i2 = -1;
            while (it2.hasNext()) {
                String str3 = (String) 18l.A0d(it2);
                String strA0o = 0SF.A0o("{{", str3, "}}");
                int iA0V = QJX.A0V(str, strA0o, i, false);
                if (iA0V >= 0 && (i2 < 0 || iA0V < i2)) {
                    String strA0o2 = 0SF.A0o("{{/", str3, "}}");
                    int iA0V2 = QJX.A0V(str, strA0o2, strA0o.length() + iA0V, false);
                    if (iA0V2 >= 0) {
                        length = iA0V2 + strA0o2.length();
                        i2 = iA0V;
                        str2 = str3;
                    }
                }
            }
            if (i2 < 0) {
                break;
            }
            sbA0q.append((CharSequence) C5285MlC.A00(str.substring(i, i2)));
            sbA0q.append((String) 39C.A01(str2, linkedHashMapA13));
            i = length;
        }
        sbA0q.append((CharSequence) C5285MlC.A00(str.substring(i)));
        return sbA0q.toString();
    }

    public static final void A01(String str, MessageDigest messageDigest) {
        byte[] bytes = str.getBytes(1Hf.A05);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(bytes.length);
        messageDigest.update(byteBufferAllocate.array());
        messageDigest.update(bytes);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    public ViewModel create(Class cls) throws 0S4, NoSuchAlgorithmException {
        boolean z;
        csz.A0q(cls, 0);
        FbUserSessionImpl fbUserSessionImpl = this.A03;
        csz.A0q(fbUserSessionImpl, 0);
        FbUserSessionImpl fbUserSessionImpl2 = (FbUserSession) fbUserSessionImpl;
        StudyQuizArgs studyQuizArgs = this.A02;
        if (csz.areEqual(studyQuizArgs.A04, fbUserSessionImpl2.A00)) {
            ThreadKey threadKey = studyQuizArgs.A03;
            boolean z2 = studyQuizArgs.A0A;
            csz.A0q(threadKey, 0);
            boolean zA1I = threadKey.A1I();
            if (!z2 ? zA1I : !zA1I) {
                z = C5267Mkt.A01(fbUserSessionImpl);
            }
        }
        N5W n5wA00 = this.A04;
        if (!z) {
            n5wA00 = null;
        } else if (n5wA00 == null) {
            n5wA00 = AbstractC4499MSa.A00(studyQuizArgs, fbUserSessionImpl);
        }
        5rq r0 = (5rq) 1DJ.A06(fbUserSessionImpl2, 98618);
        ThreadKey threadKey2 = studyQuizArgs.A03;
        9RY r1 = r0.A00(threadKey2);
        C6403NEb c6403NEbA02 = C6407NEf.A02(fbUserSessionImpl);
        String str = studyQuizArgs.A05;
        String strA10 = 4HW.A10(threadKey2);
        Bundle bundle = studyQuizArgs.A02;
        csz.A0q(bundle, 0);
        Set<String> setKeySet = bundle.keySet();
        csz.A0a(setKeySet);
        ArrayList arrayListA0z = 001.A0z();
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA0n = 001.A0n(it);
            Object obj = bundle.get(strA0n);
            if (obj != null) {
                18l.A1P(strA0n, obj, arrayListA0z);
            }
        }
        String strA0B = null;
        C6403NEb c6403NEbA00 = C6403NEb.A00(null, c6403NEbA02, null, null, null, null, null, null, strA10, str, null, 4NS.A0E(arrayListA0z), null, MGN.A06, 0.0f, -570427398, -268500995, -9, false, false, false, studyQuizArgs.A08, false, false, studyQuizArgs.A09, false, false);
        LcV lcV = new LcV(str, studyQuizArgs.A06);
        C5280Ml7 c5280Ml7A00 = NPT.A00(fbUserSessionImpl2, threadKey2, r1);
        boolean z3 = studyQuizArgs.A0A;
        InterfaceC6672NQs interfaceC6672NQs = z3 ? null : this.A01;
        LDU ldu = new LDU();
        ldu.A07 = n5wA00;
        ldu.A06 = c6403NEbA00;
        ldu.A04 = lcV;
        ldu.A05 = r1;
        ldu.A01 = c5280Ml7A00;
        ldu.A02 = interfaceC6672NQs;
        ldu.A0H = z3;
        Object obj2 = r1.A02.get();
        if (obj2 == null) {
            obj2 = 5Bo.A06;
        }
        3Bf r2 = 3Bd.A00(obj2);
        ldu.A0D = r2;
        1fT r6 = Dhg.A10((5Jf) null, r2);
        ldu.A0G = r6;
        3Bf r3 = 3Bd.A00((Object) null);
        ldu.A0C = r3;
        ldu.A0F = Dhg.A10((5Jf) null, r3);
        3Bf r4 = Dhh.A0z(false);
        ldu.A0B = r4;
        ldu.A0E = Dhg.A10((5Jf) null, r4);
        String str2 = lcV.A01;
        String str3 = lcV.A00;
        csz.A0q(str3, 1);
        if (str2 == null || str2.length() <= 0) {
            str2 = str3;
        }
        ldu.A09 = str2;
        ldu.A0A = n5wA00 != null ? AbstractC5192Mic.A02(n5wA00) : QJa.A00;
        if (n5wA00 != null) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            List<MPU> list = n5wA00.A02;
            A01(String.valueOf(list.size()), messageDigest);
            for (MPU mpu : list) {
                A01(A00(mpu.A01), messageDigest);
                List list2 = mpu.A04;
                A01(String.valueOf(list2.size()), messageDigest);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    A01(A00((C4853Mck) it2.next()), messageDigest);
                }
                A01(39B.A01(",", mpu.A02), messageDigest);
            }
            byte[] bArrDigest = messageDigest.digest();
            csz.A0a(bArrDigest);
            strA0B = 18r.A0B(L82.A01(62), bArrDigest);
        }
        ldu.A08 = strA0B;
        C5987Myo c5987Myo = new C5987Myo(ldu, 1);
        ldu.A00 = c5987Myo;
        if (ldu.A08()) {
            r1.A8v(c5987Myo);
            if (((5Bo) r6.getValue()).A02 == 0Rv.A00) {
                C5280Ml7.A00(c5280Ml7A00);
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldu;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
