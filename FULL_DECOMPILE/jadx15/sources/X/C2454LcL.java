package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2454LcL extends DataClassSuper {
    public final CharSequence A00;
    public final Integer A01;

    public C2454LcL(CharSequence charSequence, Integer num) {
        csz.A0n(charSequence);
        this.A00 = charSequence;
        this.A01 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final LI6 A00() throws 0Up {
        EnumC4059MAe enumC4059MAe;
        LI6 li6 = new LI6();
        li6.A02 = this.A00;
        ((MYP) li6).A00 = Integer.MAX_VALUE;
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            enumC4059MAe = EnumC4059MAe.TOP;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            enumC4059MAe = EnumC4059MAe.BOTTOM;
        }
        li6.A00 = enumC4059MAe;
        return li6;
    }
}
