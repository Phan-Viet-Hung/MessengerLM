package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.LpX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3219LpX extends 1NX {
    public static final CallerContext A01 = CallerContext.A0A("FDSListHeaderWithActionButtonComponentSpec");
    public CharSequence A00;

    public 1Jx render(2Gk r4) {
        csz.A0n(r4);
        C1814LGg c1814LGgA00 = AbstractC4458MQj.A00(r4.A0D);
        CharSequence charSequence = this.A00;
        csz.A0n(charSequence);
        c1814LGgA00.A03.A02 = charSequence;
        c1814LGgA00.A09 = true;
        c1814LGgA00.A0L(2J8.A03, 8.0f);
        c1814LGgA00.A0L(2J8.A08, 12.0f);
        c1814LGgA00.A01 = MD1.A03;
        1Jx r0 = c1814LGgA00.A0D(A01);
        if (r0 != null) {
            return r0;
        }
        throw 001.A0P();
    }
}
