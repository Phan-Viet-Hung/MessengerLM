package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6040Mzo implements InterfaceC6997NbQ {
    public int A00;
    public 7HS A01;
    public MGY A02;

    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) {
        csz.A0n(context);
        csz.A0o(ns1);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1);
        Drawable drawable = context.getDrawable(1Y8.A0A("IMPLEMENTATION").A01.BuO(this.A01));
        int iAYS = interfaceC7005NbaA00.AYS(this.A02, ns1.DwR());
        if (drawable != null) {
            Resources resourcesA0A = 18l.A0A(context);
            int level = drawable.getLevel();
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable(resourcesA0A).mutate();
                csz.A0a(drawable);
            }
            AbstractC1602L6v.A1A(drawable, iAYS);
            if (drawable instanceof LevelListDrawable) {
                drawable.setLevel(level);
            }
        } else {
            drawable = null;
        }
        int i = this.A00;
        MNA mna = new MNA();
        mna.A01 = drawable;
        mna.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mna;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6040Mzo) {
                C6040Mzo c6040Mzo = (C6040Mzo) obj;
                if (this.A01 != c6040Mzo.A01 || this.A00 != c6040Mzo.A00 || this.A02 != c6040Mzo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, (18k.A07(this.A01) + this.A00) * 31);
    }

    public String toString() {
        7HS r1 = this.A01;
        int i = this.A00;
        MGY mgy = this.A02;
        StringBuilder sbA0t = 001.A0t(r1, "MetaAIIconVariant(name=");
        sbA0t.append(", iconSize=");
        sbA0t.append(i);
        return 18n.A0U(mgy, ", iconColor=", sbA0t);
    }
}
