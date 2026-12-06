package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.MPq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4441MPq {
    public int A00;
    public Drawable A01;
    public InterfaceC6999NbS A02;
    public AbstractC4254MId A03;
    public AbstractC4255MIe A04;
    public AbstractC4256MIf A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4441MPq) {
                C4441MPq c4441MPq = (C4441MPq) obj;
                if (!csz.areEqual(this.A04, c4441MPq.A04) || !csz.areEqual(this.A03, c4441MPq.A03) || !csz.areEqual(this.A05, c4441MPq.A05) || this.A00 != c4441MPq.A00 || !csz.A11() || !csz.areEqual(this.A01, c4441MPq.A01) || !csz.areEqual(this.A06, c4441MPq.A06) || !csz.areEqual(this.A02, c4441MPq.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A06(this.A06, (AbstractC1600L6t.A06(002.A05(this.A05, 002.A05(this.A03, 18k.A07(this.A04))), this.A00) + 002.A04(this.A01)) * 31) * 31);
    }

    public String toString() {
        AbstractC4255MIe abstractC4255MIe = this.A04;
        AbstractC4254MId abstractC4254MId = this.A03;
        AbstractC4256MIf abstractC4256MIf = this.A05;
        int i = this.A00;
        Drawable drawable = this.A01;
        String str = this.A06;
        InterfaceC6999NbS interfaceC6999NbS = this.A02;
        StringBuilder sbA0t = 001.A0t(abstractC4255MIe, "ProfilePhotoStyleValues(roundingOptions=");
        sbA0t.append(", borderOptions=");
        sbA0t.append(abstractC4254MId);
        sbA0t.append(", shadowOptions=");
        sbA0t.append(abstractC4256MIf);
        sbA0t.append(", imageSizeDp=");
        sbA0t.append(i);
        AbstractC1604L6x.A1L(sbA0t, null);
        sbA0t.append(", photoOverlay=");
        sbA0t.append(drawable);
        sbA0t.append(", attributionLabel=");
        sbA0t.append(str);
        sbA0t.append(", badgeAddOn=");
        sbA0t.append((Object) null);
        return 18n.A0U(interfaceC6999NbS, ", pressedStateVariant=", sbA0t);
    }
}
