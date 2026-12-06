package X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8D implements Runnable {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment$onViewCreated$2";
    public final /* synthetic */ LFO A00;

    public N8D(LFO lfo) {
        this.A00 = lfo;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:13:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:28:0x0105  */
    /* JADX WARN: Code duplicated, block: B:29:0x0107  */
    /* JADX WARN: Code duplicated, block: B:30:0x010b  */
    /* JADX WARN: Code duplicated, block: B:31:0x010f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0111  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zA1C;
        int i;
        7HF r2;
        String strA03;
        C2493Ld1 c2493Ld1;
        String strA04;
        String strValueOf;
        String strA16;
        LDK ldkA0c = AbstractC1601L6u.A0c(this.A00);
        if (csz.areEqual(ldkA0c.A01.get("has_started_call"), true)) {
            return;
        }
        ldkA0c.A01.set("has_started_call", true);
        if (MRF.A00(((Lc4) ldkA0c.A0D.getValue()).A05)) {
            return;
        }
        int i2 = LDK.A00(ldkA0c).A00;
        ThreadKey threadKey = ldkA0c.A07.A00;
        if (i2 != 1) {
            if (i2 > 1) {
                zA1C = threadKey.A1C();
                i = 13;
            } else {
                i = 2;
            }
            r2 = ldkA0c.A09;
            if (r2 != null) {
                strA03 = 6jj.A03(r2);
            } else {
                strA03 = null;
            }
            if (strA03 != null) {
                if (threadKey.A1C()) {
                    strValueOf = String.valueOf(threadKey.A04);
                } else {
                    strValueOf = null;
                }
                if (threadKey.A1T()) {
                    strA16 = threadKey.A16();
                } else {
                    strA16 = null;
                }
                c2493Ld1 = new C2493Ld1(7HZ.A11, null, null, false, null, strA03, null, strA16, null, null, null, null, null, null, null, strValueOf, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, i, 0, false, false, false, false, false, false, false, false, false, false, false, false);
            } else {
                c2493Ld1 = null;
            }
            LDY ldy = ldkA0c.A0A;
            long jA12 = threadKey.A12();
            LifecycleOwner lifecycleOwner = ldkA0c.A00;
            if (r2 != null) {
                strA04 = 6jj.A03(r2);
            } else {
                strA04 = null;
            }
            7HZ r7 = ldkA0c.A02;
            boolean z = !((H8R) 19I.A0F(ldkA0c.A04)).A01();
            boolean z2 = LDK.A00(ldkA0c).A0e;
            C6438NGg c6438NGg = new C6438NGg(ldkA0c, null, 2);
            Boolean boolValueOf = Boolean.valueOf(z);
            long j = LDY.A0w;
            LDY.A02(lifecycleOwner, r7, c2493Ld1, ldy, true, boolValueOf, null, 18l.A0f(), strA04, null, c6438NGg, jA12, z2, false, true);
        }
        zA1C = threadKey.A1C();
        i = 12;
        if (!zA1C) {
            i = 2;
        }
        r2 = ldkA0c.A09;
        if (r2 != null) {
            strA03 = 6jj.A03(r2);
        } else {
            strA03 = null;
        }
        if (strA03 != null) {
            if (threadKey.A1C()) {
                strValueOf = String.valueOf(threadKey.A04);
            } else {
                strValueOf = null;
            }
            if (threadKey.A1T()) {
                strA16 = threadKey.A16();
            } else {
                strA16 = null;
            }
            c2493Ld1 = new C2493Ld1(7HZ.A11, null, null, false, null, strA03, null, strA16, null, null, null, null, null, null, null, strValueOf, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, i, 0, false, false, false, false, false, false, false, false, false, false, false, false);
        } else {
            c2493Ld1 = null;
        }
        LDY ldy2 = ldkA0c.A0A;
        long jA13 = threadKey.A12();
        LifecycleOwner lifecycleOwner2 = ldkA0c.A00;
        if (r2 != null) {
            strA04 = 6jj.A03(r2);
        } else {
            strA04 = null;
        }
        7HZ r8 = ldkA0c.A02;
        boolean z3 = !((H8R) 19I.A0F(ldkA0c.A04)).A01();
        boolean z4 = LDK.A00(ldkA0c).A0e;
        C6438NGg c6438NGg2 = new C6438NGg(ldkA0c, null, 2);
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        long j2 = LDY.A0w;
        LDY.A02(lifecycleOwner2, r8, c2493Ld1, ldy2, true, boolValueOf2, null, 18l.A0f(), strA04, null, c6438NGg2, jA13, z4, false, true);
    }
}
