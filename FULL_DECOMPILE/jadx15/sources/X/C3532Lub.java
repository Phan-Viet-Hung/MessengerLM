package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3532Lub extends 1NX {
    public long A00;
    public MigColorScheme A01;
    public LyricsEntry A02;
    public List A03;
    public fum A04;
    public fum A05;
    public boolean A06;

    public static final int A03(LyricsEntry lyricsEntry, C3532Lub c3532Lub) {
        Object next;
        List list = c3532Lub.A03;
        Iterator it = 3Bc.A0J(list).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Object obj = list.get(001.A00(next));
            if (lyricsEntry != null) {
                if (csz.areEqual(obj, lyricsEntry)) {
                    break;
                }
            } else if (((LyricsEntry) obj).A00 > c3532Lub.A00) {
                break;
            }
        }
        Number number = (Number) next;
        return number != null ? number.intValue() : AbstractC1600L6t.A0C(list, 1);
    }

    public static final void A04(62i r4, int i) {
        RecyclerView recyclerViewA00 = r4.A00();
        if (recyclerViewA00 != null) {
            6C7 r3 = recyclerViewA00.A0J;
            if (!(r3 instanceof LinearLayoutManager) || r3 == null) {
                return;
            }
            WEr wEr = new WEr(recyclerViewA00.getContext(), recyclerViewA00, 2);
            ((6IO) wEr).A00 = i;
            r3.A1B(wEr);
        }
    }

    public 1Jx render(2Gk r56) {
        csz.A0q(r56, 0);
        r56.A09(1317677056, 0);
        try {
            2np r3 = L75.A00(r56, 140);
            r56.A09(1317677057, 0);
            2np r7 = L75.A00(r56, 141);
            r56.A09(1317677058, 0);
            2np r20 = L75.A00(r56, 143);
            r56.A09(1317677059, 0);
            C4690MZx c4690MZx = (C4690MZx) C1617L7k.A01(r56, r7, new Object[]{r7}, 111);
            r56.A07();
            r56.A09(1317677060, 0);
            List list = this.A03;
            List listA15 = Fv6.A15(r56, C1617L7k.A04(this, 112), new Object[]{list});
            r56.A09(1317677061, 0);
            62i r14 = AbstractC1601L6u.A0b(r56);
            r56.A09(1317677062, 0);
            5AT r44 = (5AT) 2Gp.A00(r56, new C6554NMc(12, c4690MZx, r7, this, r20, listA15), new Object[]{r7, c4690MZx, list, this.A02, this.A05, this.A04});
            r56.A07();
            r56.A09(1317677063, 0);
            LE6 le6 = (LE6) L75.A02(r56, new Object[0], 142);
            r56.A07();
            r56.A09(1317677064, 0);
            2Vw.A00(r56, C1617L7k.A04(r3, 110), new Object[]{list});
            r56.A07();
            r56.A09(1317677065, 0);
            Long lValueOf = Long.valueOf(this.A00);
            Boolean boolValueOf = Boolean.valueOf(this.A06);
            2Vw.A00(r56, new C6554NMc(11, r3, r7, this, r14, r20), new Object[]{lValueOf, boolValueOf});
            r56.A07();
            r56.A09(-2101684145, 0);
            C1664L9f.A04(r56, r7, this, new Object[]{boolValueOf}, 20);
            r56.A07();
            r56.A09(-2101684144, 0);
            2mN r11 = Fv3.A0X("lyrics_key");
            Fv6.A1G(r11, 2ae.A00);
            Fv3.A1F(new 1ja(), r11, 1000);
            2mc.A00(r56, r11);
            r56.A07();
            r56.A09(-2101684143, 0);
            Function1 function1A01 = C6616NOn.A01(r56, c4690MZx, r7, 126);
            r56.A09(-2101684142, 0);
            Function1 function1A0r = Fv4.A0r(r56, L8U.A00(c4690MZx, r7, this, r14, 30));
            20X r8 = 1Rt.A02;
            1PS r5 = r56.A0D;
            1Rt r21 = 20Y.A0W(4bK.A01(r5, r8, "lyrics_key"), function1A01);
            long jA0P = 2J6.A0P();
            C6641NPm c6641NPm = new C6641NPm(r3, 1);
            1S9 r32 = 1S9.A06(jA0P);
            long jA07 = ANS.A07();
            2As r45 = 2As.A04;
            6C6 r16 = 8et.A0U;
            04s r6 = r5.A03.A01;
            XTE xte = r6.A06;
            boolean z = r6.A0O;
            boolean z2 = r6.A0g;
            Integer num = 0Rv.A00;
            8ek r4 = Fv3.A0b(r5);
            8ek.A05(r4, 3Bc.A0J(list), L8W.A03(this, 121), new L95(9, function1A0r, listA15, this));
            return new 8er(r16, le6, (5yA) null, (9S6) null, (2Cj) null, r21, (2rI) null, (5pK) null, 9Pv.A03((Vxs) null, r5, xte, r44, r45, (Float) null, 1, Integer.MIN_VALUE, AbstractC1601L6u.A03(r5, 1, jA07), false, z, false, false, z2), r4.A01, r14, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r32, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, c6641NPm, true, true, true, true, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
