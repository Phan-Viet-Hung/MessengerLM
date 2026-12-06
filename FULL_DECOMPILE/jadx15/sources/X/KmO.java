package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.meta.hatch.ui.chat.client.HatchChatClient;
import com.meta.hatch.ui.ideas.image.HatchIdeaImageLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmO extends Vuw implements 1X6 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmO(Object obj, int i) {
        super(7);
        this.$t = i;
        this.A00 = obj;
    }

    public static int A00(Object obj, Object obj2, Object obj3) {
        csz.A0n(obj);
        csz.A0q(obj2, 3);
        csz.A0q(obj3, 6);
        return 3;
    }

    public static Long A01(JGz jGz, ThreadKey threadKey, K4u k4u) {
        if (jGz == null) {
            K4u.A02(k4u);
            jGz = K4O.A00(threadKey);
        }
        return Long.valueOf(jGz.mValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i;
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative;
        Object[] objArr;
        4cu[] r49;
        switch (this.$t) {
            case 0:
                ThreadKey threadKey = (ThreadKey) obj2;
                long jA04 = 001.A04(obj3);
                JHM jhm = (JHM) obj4;
                3WQ r2 = (3WQ) obj7;
                int iA00 = A00(obj, jhm, r2);
                K5Y k5y = (K5Y) this.A00;
                K4u k4u = (K4u) 19I.A0F(k5y.A05);
                FbUserSession fbUserSession = k5y.A03;
                i = 0;
                csz.A0q(fbUserSession, 0);
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                long j = jhm.mValue;
                long jLongValue = HqF.A0N((JHI) obj5, fbUserSession, threadKey, k4u).longValue();
                Long lA01 = A01((JGz) obj6, threadKey, k4u);
                String strA01 = K4u.A01(threadKey);
                long j2 = r2.value;
                Long lValueOf = j2 != 3WQ.A05.value ? Long.valueOf(j2) : null;
                Byte bA0d = HqA.A0d();
                Long lValueOf2 = Long.valueOf(j);
                Long lValueOf3 = Long.valueOf(jA04);
                Integer numValueOf = Integer.valueOf(iA00);
                Long lValueOf4 = Long.valueOf(jLongValue);
                Integer numA0W = HqB.A0W();
                objArr = new Object[32];
                System.arraycopy(new Object[]{0, 0L, bA0d, lValueOf2, 0, 0L, bA0d, lValueOf3, numValueOf, 0L, (byte) 0, obj, 0, 0L, bA0d, lValueOf4, 0, 0L, bA0d, 0L, numA0W, 0L, (byte) 0, lA01, numValueOf, 0L, bA0d}, 0, objArr, 0, 27);
                HqC.A1U(new Object[]{strA01, numA0W, 0L, (byte) 0, lValueOf}, objArr);
                r49 = JdJ.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, i, i, 8, objArr, r49);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ThreadKey threadKey2 = (ThreadKey) obj2;
                long jA05 = 001.A04(obj3);
                JHM jhm2 = (JHM) obj4;
                3WQ r3 = (3WQ) obj7;
                int iA01 = A00(obj, jhm2, r3);
                K5Y k5y2 = (K5Y) this.A00;
                K4u k4u2 = (K4u) 19I.A0F(k5y2.A05);
                FbUserSession fbUserSession2 = k5y2.A03;
                i = 0;
                csz.A0q(fbUserSession2, 0);
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                long j3 = jhm2.mValue;
                long jLongValue2 = HqF.A0N((JHI) obj5, fbUserSession2, threadKey2, k4u2).longValue();
                Long lA02 = A01((JGz) obj6, threadKey2, k4u2);
                String strA02 = K4u.A01(threadKey2);
                long j4 = r3.value;
                Long lValueOf5 = j4 != 3WQ.A05.value ? Long.valueOf(j4) : null;
                Byte bA0d2 = HqA.A0d();
                Long lValueOf6 = Long.valueOf(j3);
                Long lValueOf7 = Long.valueOf(jA05);
                Integer numValueOf2 = Integer.valueOf(iA01);
                Long lValueOf8 = Long.valueOf(jLongValue2);
                Integer numA0W2 = HqB.A0W();
                objArr = new Object[32];
                System.arraycopy(new Object[]{0, 0L, bA0d2, lValueOf6, 0, 0L, bA0d2, lValueOf7, numValueOf2, 0L, (byte) 0, obj, 0, 0L, bA0d2, lValueOf8, 0, 0L, bA0d2, 0L, numA0W2, 0L, (byte) 0, lA02, numValueOf2, 0L, bA0d2}, 0, objArr, 0, 27);
                HqC.A1U(new Object[]{strA02, numA0W2, 0L, (byte) 0, lValueOf5}, objArr);
                r49 = JdM.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, i, i, 8, objArr, r49);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadKey threadKey3 = (ThreadKey) obj2;
                long jA06 = 001.A04(obj3);
                JHM jhm3 = (JHM) obj4;
                3WQ r4 = (3WQ) obj7;
                int iA02 = A00(obj, jhm3, r4);
                K5Y k5y3 = (K5Y) this.A00;
                K4u k4u3 = (K4u) 19I.A0F(k5y3.A05);
                FbUserSession fbUserSession3 = k5y3.A03;
                i = 0;
                csz.A0q(fbUserSession3, 0);
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                long j5 = jhm3.mValue;
                long jLongValue3 = HqF.A0N((JHI) obj5, fbUserSession3, threadKey3, k4u3).longValue();
                Long lA03 = A01((JGz) obj6, threadKey3, k4u3);
                String strA03 = K4u.A01(threadKey3);
                long j6 = r4.value;
                Long lValueOf9 = j6 != 3WQ.A05.value ? Long.valueOf(j6) : null;
                Byte bA0d3 = HqA.A0d();
                Long lValueOf10 = Long.valueOf(j5);
                Long lValueOf11 = Long.valueOf(jA06);
                Integer numValueOf3 = Integer.valueOf(iA02);
                Long lValueOf12 = Long.valueOf(jLongValue3);
                Integer numA0W3 = HqB.A0W();
                objArr = new Object[32];
                System.arraycopy(new Object[]{0, 0L, bA0d3, lValueOf10, 0, 0L, bA0d3, lValueOf11, numValueOf3, 0L, (byte) 0, obj, 0, 0L, bA0d3, lValueOf12, 0, 0L, bA0d3, 0L, numA0W3, 0L, (byte) 0, lA03, numValueOf3, 0L, bA0d3}, 0, objArr, 0, 27);
                HqC.A1U(new Object[]{strA03, numA0W3, 0L, (byte) 0, lValueOf9}, objArr);
                r49 = JdO.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, i, i, 8, objArr, r49);
                break;
            case 3:
                ThreadKey threadKey4 = (ThreadKey) obj2;
                long jA07 = 001.A04(obj3);
                JHM jhm4 = (JHM) obj4;
                3WQ r5 = (3WQ) obj7;
                int iA03 = A00(obj, jhm4, r5);
                K5Y k5y4 = (K5Y) this.A00;
                K4u k4u4 = (K4u) 19I.A0F(k5y4.A05);
                FbUserSession fbUserSession4 = k5y4.A03;
                i = 0;
                csz.A0q(fbUserSession4, 0);
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                long j7 = jhm4.mValue;
                long jLongValue4 = HqF.A0N((JHI) obj5, fbUserSession4, threadKey4, k4u4).longValue();
                Long lA04 = A01((JGz) obj6, threadKey4, k4u4);
                String strA04 = K4u.A01(threadKey4);
                long j8 = r5.value;
                Long lValueOf13 = j8 != 3WQ.A05.value ? Long.valueOf(j8) : null;
                Byte bA0d4 = HqA.A0d();
                Long lValueOf14 = Long.valueOf(j7);
                Long lValueOf15 = Long.valueOf(jA07);
                Integer numValueOf4 = Integer.valueOf(iA03);
                Long lValueOf16 = Long.valueOf(jLongValue4);
                Integer numA0W4 = HqB.A0W();
                objArr = new Object[32];
                System.arraycopy(new Object[]{0, 0L, bA0d4, lValueOf14, 0, 0L, bA0d4, lValueOf15, numValueOf4, 0L, (byte) 0, obj, 0, 0L, bA0d4, lValueOf16, 0, 0L, bA0d4, 0L, numA0W4, 0L, (byte) 0, lA04, numValueOf4, 0L, bA0d4}, 0, objArr, 0, 27);
                HqC.A1U(new Object[]{strA04, numA0W4, 0L, (byte) 0, lValueOf13}, objArr);
                r49 = JdN.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, i, i, 8, objArr, r49);
                break;
            case 4:
                ThreadKey threadKey5 = (ThreadKey) obj2;
                long jA08 = 001.A04(obj3);
                JHM jhm5 = (JHM) obj4;
                3WQ r6 = (3WQ) obj7;
                int iA04 = A00(obj, jhm5, r6);
                K5Y k5y5 = (K5Y) this.A00;
                K4u k4u5 = (K4u) 19I.A0F(k5y5.A05);
                FbUserSession fbUserSession5 = k5y5.A03;
                i = 0;
                csz.A0q(fbUserSession5, 0);
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                long j9 = jhm5.mValue;
                long jLongValue5 = HqF.A0N((JHI) obj5, fbUserSession5, threadKey5, k4u5).longValue();
                Long lA05 = A01((JGz) obj6, threadKey5, k4u5);
                String strA05 = K4u.A01(threadKey5);
                long j10 = r6.value;
                Long lValueOf17 = j10 != 3WQ.A05.value ? Long.valueOf(j10) : null;
                Byte bA0d5 = HqA.A0d();
                Long lValueOf18 = Long.valueOf(j9);
                Long lValueOf19 = Long.valueOf(jA08);
                Integer numValueOf5 = Integer.valueOf(iA04);
                Long lValueOf20 = Long.valueOf(jLongValue5);
                Integer numA0W5 = HqB.A0W();
                objArr = new Object[32];
                System.arraycopy(new Object[]{0, 0L, bA0d5, lValueOf18, 0, 0L, bA0d5, lValueOf19, numValueOf5, 0L, (byte) 0, obj, 0, 0L, bA0d5, lValueOf20, 0, 0L, bA0d5, 0L, numA0W5, 0L, (byte) 0, lA05, numValueOf5, 0L, bA0d5}, 0, objArr, 0, 27);
                HqC.A1U(new Object[]{strA05, numA0W5, 0L, (byte) 0, lValueOf17}, objArr);
                r49 = JdK.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, i, i, 8, objArr, r49);
                break;
            default:
                String str = (String) obj;
                YhE yhE = (YhE) obj2;
                FtG ftG = (FtG) obj3;
                String str2 = (String) obj4;
                XgE xgE = (XgE) obj5;
                0T5 r7 = (0T5) obj6;
                int iA05 = 001.A00(obj7);
                Fv6.A1X(str, yhE, ftG);
                int i2 = (iA05 & 6) == 0 ? (r7.AVu(str) ? 4 : 2) | iA05 : iA05;
                if ((iA05 & 48) == 0) {
                    i2 |= r7.AVu(yhE) ? 32 : 16;
                }
                if ((iA05 & 384) == 0) {
                    i2 |= r7.AVu(ftG) ? 256 : 128;
                }
                if ((iA05 & 3072) == 0) {
                    i2 |= r7.AVu(str2) ? 2048 : 1024;
                }
                if ((iA05 & 24576) == 0) {
                    i2 |= r7.AVu(xgE) ? 16384 : 8192;
                }
                if (!r7.FrG(i2 & 1, (74899 & i2) != 74898)) {
                    r7.Fug();
                } else {
                    int i3 = i2 << 3;
                    EuK.A01(r7, yhE, xgE, ftG, (HatchIdeaImageLoader) ((HatchChatClient) this.A00).A0T.getValue(), str, str2, (Function0) null, 0, ((i2 << 6) & 57344) | (i2 & 14) | 64 | (i3 & 896) | (i2 & 7168) | (458752 & i3), 192);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
