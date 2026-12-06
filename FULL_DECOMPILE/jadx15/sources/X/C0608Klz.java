package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0608Klz extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608Klz(JHM jhm, JHI jhi, JGz jGz, FbUserSession fbUserSession, ThreadKey threadKey, K4u k4u, String str, int i, long j) {
        super(1);
        this.$t = i;
        switch (i) {
            case 0:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 14:
            case 15:
            case 16:
                this.A06 = k4u;
                this.A05 = threadKey;
                this.A00 = j;
                this.A02 = fbUserSession;
                this.A07 = str;
                this.A01 = jhm;
                this.A03 = jhi;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 12:
            case 13:
            default:
                this.A03 = jhi;
                this.A06 = k4u;
                this.A02 = fbUserSession;
                this.A05 = threadKey;
                this.A01 = jhm;
                this.A00 = j;
                this.A07 = str;
                break;
        }
        this.A04 = jGz;
    }

    public static HzM A00(0dC r5, ThreadKey threadKey, String str, C0608Klz c0608Klz) {
        r5.A06(str, Long.valueOf(c0608Klz.A00));
        K5U k5u = (K5U) c0608Klz.A06;
        return K5U.A00((JHM) c0608Klz.A02, (JHI) c0608Klz.A04, (FbUserSession) c0608Klz.A03, threadKey, k5u, c0608Klz.A07);
    }

    public static K4u A01(0dC r2, String str, C0608Klz c0608Klz) {
        r2.A06(str, Long.valueOf(c0608Klz.A00));
        return (K4u) c0608Klz.A06;
    }

    public static String A02(0dC r2, ThreadKey threadKey) {
        r2.A07("id", K4u.A01(threadKey));
        return "id";
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0253 A[PHI: r0 r2 r3 r5 r8 r9 r10
      0x0253: PHI (r0v41 X.K4u) = 
      (r0v20 X.K4u)
      (r0v22 X.K4u)
      (r0v24 X.K4u)
      (r0v26 X.K4u)
      (r0v28 X.K4u)
      (r0v30 X.K4u)
      (r0v32 X.K4u)
      (r0v34 X.K4u)
      (r0v36 X.K4u)
      (r0v38 X.K4u)
      (r0v40 X.K4u)
      (r0v46 X.K4u)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r2v17 X.HyZ) = 
      (r2v6 X.HyZ)
      (r2v7 X.HyZ)
      (r2v8 X.HyZ)
      (r2v9 X.HyZ)
      (r2v10 X.HyZ)
      (r2v11 X.HyZ)
      (r2v12 X.HyZ)
      (r2v13 X.HyZ)
      (r2v14 X.HyZ)
      (r2v15 X.HyZ)
      (r2v16 X.HyZ)
      (r2v20 X.HyZ)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r3v17 X.Hya) = 
      (r3v6 X.Hya)
      (r3v7 X.Hya)
      (r3v8 X.Hya)
      (r3v9 X.Hya)
      (r3v10 X.Hya)
      (r3v11 X.Hya)
      (r3v12 X.Hya)
      (r3v13 X.Hya)
      (r3v14 X.Hya)
      (r3v15 X.Hya)
      (r3v16 X.Hya)
      (r3v20 X.Hya)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r5v22 X.JHM) = 
      (r5v1 X.JHM)
      (r5v3 X.JHM)
      (r5v5 X.JHM)
      (r5v7 X.JHM)
      (r5v9 X.JHM)
      (r5v11 X.JHM)
      (r5v13 X.JHM)
      (r5v15 X.JHM)
      (r5v17 X.JHM)
      (r5v19 X.JHM)
      (r5v21 X.JHM)
      (r5v25 X.JHM)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r8v22 com.facebook.auth.usersession.FbUserSession) = 
      (r8v1 com.facebook.auth.usersession.FbUserSession)
      (r8v3 com.facebook.auth.usersession.FbUserSession)
      (r8v5 com.facebook.auth.usersession.FbUserSession)
      (r8v7 com.facebook.auth.usersession.FbUserSession)
      (r8v9 com.facebook.auth.usersession.FbUserSession)
      (r8v11 com.facebook.auth.usersession.FbUserSession)
      (r8v13 com.facebook.auth.usersession.FbUserSession)
      (r8v15 com.facebook.auth.usersession.FbUserSession)
      (r8v17 com.facebook.auth.usersession.FbUserSession)
      (r8v19 com.facebook.auth.usersession.FbUserSession)
      (r8v21 com.facebook.auth.usersession.FbUserSession)
      (r8v25 com.facebook.auth.usersession.FbUserSession)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r9v22 com.facebook.messaging.model.threadkey.ThreadKey) = 
      (r9v1 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v3 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v5 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v7 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v9 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v11 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v13 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v15 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v17 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v19 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v21 com.facebook.messaging.model.threadkey.ThreadKey)
      (r9v25 com.facebook.messaging.model.threadkey.ThreadKey)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r10v11 java.lang.String) = 
      (r10v0 java.lang.String)
      (r10v1 java.lang.String)
      (r10v2 java.lang.String)
      (r10v3 java.lang.String)
      (r10v4 java.lang.String)
      (r10v5 java.lang.String)
      (r10v6 java.lang.String)
      (r10v7 java.lang.String)
      (r10v8 java.lang.String)
      (r10v9 java.lang.String)
      (r10v10 java.lang.String)
      (r10v13 java.lang.String)
     binds: [B:46:0x0251, B:43:0x022a, B:40:0x0203, B:37:0x01dc, B:34:0x01b4, B:31:0x018c, B:28:0x0164, B:25:0x013c, B:22:0x0114, B:19:0x00ec, B:16:0x00c4, B:13:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0261  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Hya hzI;
        HyZ hzH;
        HzM hzMA00;
        ThreadKey threadKey;
        K4u k4uA01;
        FbUserSession fbUserSession;
        String str;
        JHM jhm;
        JHI jhiA00;
        JGz jGzA00;
        0dB r12 = (0dB) obj;
        switch (this.$t) {
            case 0:
                hzI = new Hya();
                threadKey = (ThreadKey) this.A05;
                String strA02 = A02(hzI, threadKey);
                hzH = new HyZ();
                k4uA01 = A01(hzH, strA02, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 12:
            case 13:
            default:
                JHI jhiA01 = (JHI) this.A03;
                if (jhiA01 == null) {
                    K4u k4u = (K4u) this.A06;
                    jhiA01 = K4u.A00(k4u).A00((FbUserSession) this.A02, (ThreadKey) this.A05);
                }
                r12.A0B(jhiA01, "source");
                r12.A0B((JHM) this.A01, "entry_point");
                r12.A00.A8A("source_owner", 0);
                ThreadKey threadKey2 = (ThreadKey) this.A05;
                r12.A0F("thread_id", K4u.A01(threadKey2));
                r12.A0E("other_user_id", Long.valueOf(this.A00));
                r12.A0F("request_id", this.A07);
                JGz jGzA01 = (JGz) this.A04;
                if (jGzA01 == null) {
                    K4u.A02((K4u) this.A06);
                    jGzA01 = K4O.A00(threadKey2);
                }
                r12.A0B(jGzA01, "source_type");
                break;
            case 4:
                hzI = new Hyc();
                threadKey = (ThreadKey) this.A05;
                String strA03 = A02(hzI, threadKey);
                hzH = new Hyb();
                k4uA01 = A01(hzH, strA03, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 5:
                hzI = new Hye();
                threadKey = (ThreadKey) this.A05;
                String strA04 = A02(hzI, threadKey);
                hzH = new Hyd();
                k4uA01 = A01(hzH, strA04, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 6:
                hzI = new Hym();
                threadKey = (ThreadKey) this.A05;
                String strA05 = A02(hzI, threadKey);
                hzH = new Hyl();
                k4uA01 = A01(hzH, strA05, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 7:
                hzI = new Hyo();
                threadKey = (ThreadKey) this.A05;
                String strA06 = A02(hzI, threadKey);
                hzH = new Hyn();
                k4uA01 = A01(hzH, strA06, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 8:
                hzI = new Hyq();
                threadKey = (ThreadKey) this.A05;
                String strA07 = A02(hzI, threadKey);
                hzH = new Hyp();
                k4uA01 = A01(hzH, strA07, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 9:
                hzI = new Hys();
                threadKey = (ThreadKey) this.A05;
                String strA08 = A02(hzI, threadKey);
                hzH = new Hyr();
                k4uA01 = A01(hzH, strA08, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 10:
                hzI = new Hyu();
                threadKey = (ThreadKey) this.A05;
                String strA09 = A02(hzI, threadKey);
                hzH = new Hyt();
                k4uA01 = A01(hzH, strA09, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 11:
                hzI = new Hyw();
                threadKey = (ThreadKey) this.A05;
                String strA010 = A02(hzI, threadKey);
                hzH = new Hyv();
                k4uA01 = A01(hzH, strA010, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 14:
                hzI = new Hyg();
                threadKey = (ThreadKey) this.A05;
                String strA011 = A02(hzI, threadKey);
                hzH = new Hyf();
                k4uA01 = A01(hzH, strA011, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 15:
                hzI = new Hyi();
                threadKey = (ThreadKey) this.A05;
                String strA012 = A02(hzI, threadKey);
                hzH = new Hyh();
                k4uA01 = A01(hzH, strA012, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 16:
                hzI = new Hyk();
                threadKey = (ThreadKey) this.A05;
                String strA013 = A02(hzI, threadKey);
                hzH = new Hyj();
                k4uA01 = A01(hzH, strA013, this);
                fbUserSession = (FbUserSession) this.A02;
                str = this.A07;
                jhm = (JHM) this.A01;
                jhiA00 = (JHI) this.A03;
                if (jhiA00 == null) {
                    jhiA00 = K4u.A00(k4uA01).A00(fbUserSession, threadKey);
                }
                jGzA00 = (JGz) this.A04;
                if (jGzA00 == null) {
                    K4u.A02(k4uA01);
                    jGzA00 = K4O.A00(threadKey);
                }
                hzMA00 = ((JqN) 19I.A0F(k4uA01.A00)).A00(jhm, jhiA00, jGzA00, fbUserSession, threadKey, str);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 17:
                hzI = new Hyy();
                Long l = (Long) this.A01;
                ThreadKey threadKey3 = (ThreadKey) this.A05;
                String strA01 = K5U.A01(hzI, threadKey3, l);
                hzH = new Hyx();
                hzMA00 = A00(hzH, threadKey3, strA01, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 18:
                hzI = new HzA();
                Long l2 = (Long) this.A01;
                ThreadKey threadKey4 = (ThreadKey) this.A05;
                String strA014 = K5U.A01(hzI, threadKey4, l2);
                hzH = new Hz9();
                hzMA00 = A00(hzH, threadKey4, strA014, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 19:
                hzI = new HzC();
                Long l3 = (Long) this.A01;
                ThreadKey threadKey5 = (ThreadKey) this.A05;
                String strA015 = K5U.A01(hzI, threadKey5, l3);
                hzH = new HzB();
                hzMA00 = A00(hzH, threadKey5, strA015, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 20:
                hzI = new HzE();
                Long l4 = (Long) this.A01;
                ThreadKey threadKey6 = (ThreadKey) this.A05;
                String strA016 = K5U.A01(hzI, threadKey6, l4);
                hzH = new HzD();
                hzMA00 = A00(hzH, threadKey6, strA016, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 21:
                hzI = new HzG();
                Long l5 = (Long) this.A01;
                ThreadKey threadKey7 = (ThreadKey) this.A05;
                String strA017 = K5U.A01(hzI, threadKey7, l5);
                hzH = new HzF();
                hzMA00 = A00(hzH, threadKey7, strA017, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
            case 22:
                hzI = new HzI();
                Long l6 = (Long) this.A01;
                ThreadKey threadKey8 = (ThreadKey) this.A05;
                String strA018 = K5U.A01(hzI, threadKey8, l6);
                hzH = new HzH();
                hzMA00 = A00(hzH, threadKey8, strA018, this);
                r12.A0C(hzMA00, "data");
                HqD.A1C(r12, hzI, hzH);
                break;
        }
        return r12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608Klz(JHM jhm, JHI jhi, FbUserSession fbUserSession, ThreadKey threadKey, K5U k5u, Long l, String str, int i, long j) {
        super(1);
        this.$t = i;
        this.A06 = k5u;
        this.A01 = l;
        this.A05 = threadKey;
        this.A00 = j;
        this.A03 = fbUserSession;
        this.A07 = str;
        this.A02 = jhm;
        this.A04 = jhi;
    }
}
