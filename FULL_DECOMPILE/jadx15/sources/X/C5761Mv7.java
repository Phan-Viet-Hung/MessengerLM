package X;

import android.content.res.Resources;
import com.google.common.collect.ImmutableList;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: X.Mv7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5761Mv7 implements Bmf {
    public float A00;
    public int A01;
    public long A02;
    public 19I A03;
    public 19I A04;
    public String A05;
    public boolean A06;

    public ImmutableList Bg7() {
        String string;
        String strA0y;
        long j = this.A02;
        if (j <= 0) {
            string = "";
        } else {
            Date dateA0q = Dhi.A0q(j);
            String strValueOf = String.valueOf(Calendar.getInstance(((3Bm) 19I.A0F(this.A04)).B0k()).get(1));
            String strA17 = AbstractC1602L6v.A17("yyyy", dateA0q, ((3Bm) 19I.A0F(this.A04)).B0k());
            if (strValueOf.equals(strA17)) {
                strA17 = ((2qc) 19I.A0F(this.A03)).A04().format(dateA0q);
            }
            string = 0ZN.A00().getResources().getString(2132021567, strA17);
            csz.A0p(string);
        }
        if (this.A06) {
            int i = this.A01;
            Resources resources = 0ZN.A00().getResources();
            if (i > 0) {
                String strA0i = 4HX.A0i(resources, this.A01, 2131886159);
                csz.A0a(strA0i);
                StringBuilder sbA0q = 001.A0q();
                sbA0q.append(this.A00);
                strA0y = 18n.A0W(" ★  · ", strA0i, sbA0q);
            } else {
                strA0y = 4HW.A0y(resources, this.A05, 2132021568);
            }
            if (strA0y != null) {
                return ImmutableList.of(string, strA0y);
            }
        }
        return ImmutableList.of(string);
    }

    public CharSequence C8Q() {
        return null;
    }
}
