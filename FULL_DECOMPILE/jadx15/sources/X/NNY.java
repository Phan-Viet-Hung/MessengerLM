package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNY extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNY(Object obj, Object obj2, Object obj3, String str, int i, int i2, boolean z) {
        super(1);
        this.$t = i2;
        this.A04 = str;
        this.A03 = obj;
        this.A02 = obj2;
        this.A05 = z;
        this.A00 = i;
        this.A01 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C5160Mhz c5160Mhz;
        C3507LuB c3507LuB;
        Uri uri;
        String str;
        String str2;
        String str3;
        InspirationViewModel inspirationViewModel;
        AbstractC4270MIt abstractC4270MIt;
        if (this.$t == 0) {
            2J3 r5 = (2J3) obj;
            csz.A0q(r5, 0);
            UserKey userKeyA01 = UserKey.A01(this.A04);
            Tkc tkc = (Tkc) this.A03;
            2Qp r0 = Tkc.A1i;
            MigColorScheme migColorScheme = tkc.A0Q;
            FbUserSession fbUserSession = tkc.A04;
            String str4 = ((ToU) this.A02).A0G;
            if (str4 == null) {
                str4 = "";
            }
            2sW r13 = 2sV.A08;
            2qm r15 = (tkc.A1e && this.A05) ? 2qm.A03 : 2qm.A09;
            int i = this.A00;
            3HB r8 = new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, r13, (2sZ) null, r15, 2qm.A09, 2sY.A05, migColorScheme, userKeyA01, (PicSquare) null, (685) this.A01, (Long) null, str4, "CloseFriendsFeedRow", (int[]) null, i, false, false, false);
            List list = r5.A01;
            Fv4.A1E(r8, r5, (String) null, list);
            if (!tkc.A1e) {
                Fv4.A1E(new C3229Lph(Fv8.A0U(AbstractC1600L6t.A0S(), ANS.A07()), this.A05), r5, (String) null, list);
            }
        } else if (!this.A05) {
            Object obj2 = this.A02;
            MBZ mbz = MBZ.CAMERA_ROLL_IMAGES;
            if (obj2 == mbz) {
                c3507LuB = (C3507LuB) this.A03;
                1Rt r1 = C3507LuB.A03;
                InspirationViewModel inspirationViewModel2 = c3507LuB.A02;
                c5160Mhz = (C5160Mhz) this.A01;
                uri = c5160Mhz.A00;
                String strValueOf = String.valueOf(uri);
                M5D m5d = new M5D();
                m5d.A00 = strValueOf;
                abstractC4270MIt = m5d;
                inspirationViewModel = inspirationViewModel2;
            } else {
                if (obj2 == MBZ.IMAGINE_USER_UPLOADED_IMAGE) {
                    c5160Mhz = (C5160Mhz) this.A01;
                    if (csz.areEqual(c5160Mhz.A04, EnumC4214MGh.A03.toString())) {
                        c3507LuB = (C3507LuB) this.A03;
                        1Rt r2 = C3507LuB.A03;
                        InspirationViewModel inspirationViewModel3 = c3507LuB.A02;
                        String str5 = c5160Mhz.A06;
                        EnumC4081MBb enumC4081MBb = inspirationViewModel3.A06;
                        uri = null;
                        csz.A0o(enumC4081MBb);
                        M5F m5f = new M5F();
                        m5f.A01 = str5;
                        m5f.A00 = enumC4081MBb;
                        m5f.A02 = false;
                        abstractC4270MIt = m5f;
                        inspirationViewModel = inspirationViewModel3;
                    }
                    InspirationViewModel inspirationViewModel4 = c3507LuB.A02;
                    String str6 = this.A04;
                    if (obj2 != mbz) {
                        str = c5160Mhz.A08;
                        if (str == null) {
                            str = "";
                        }
                    } else if (c5160Mhz.A00 == null) {
                        str = "gallery";
                    } else {
                        str = "image";
                    }
                    int i2 = this.A00;
                    if (obj2 != mbz) {
                        str2 = c5160Mhz.A06;
                    } else if (c5160Mhz.A00 == null) {
                        str2 = "gallery";
                    } else {
                        str2 = "image";
                    }
                    str3 = c5160Mhz.A04;
                    if (str3 == null) {
                        str3 = "";
                    }
                    csz.A0n(str6);
                    csz.A0o(str);
                    N2B n2b = new N2B();
                    n2b.A02 = str6;
                    n2b.A03 = str;
                    n2b.A00 = i2;
                    n2b.A04 = str2;
                    n2b.A01 = str3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    inspirationViewModel4.A06(n2b);
                }
                c5160Mhz = (C5160Mhz) this.A01;
                boolean zAreEqual = csz.areEqual(c5160Mhz.A04, EnumC4214MGh.A04.toString());
                c3507LuB = (C3507LuB) this.A03;
                1Rt r3 = C3507LuB.A03;
                if (zAreEqual) {
                    InspirationViewModel inspirationViewModel5 = c3507LuB.A02;
                    String str7 = c5160Mhz.A07;
                    if (str7 == null) {
                        str7 = c5160Mhz.A06;
                    }
                    InspirationViewModel.A04(inspirationViewModel5, str7, false, true);
                } else {
                    InspirationViewModel inspirationViewModel6 = c3507LuB.A02;
                    String str8 = c5160Mhz.A07;
                    if (str8 == null) {
                        str8 = c5160Mhz.A06;
                    }
                    InspirationViewModel.A04(inspirationViewModel6, str8, false, false);
                }
                InspirationViewModel inspirationViewModel7 = c3507LuB.A02;
                String str9 = this.A04;
                if (obj2 != mbz) {
                    str = c5160Mhz.A08;
                    if (str == null) {
                        str = "";
                    }
                } else if (c5160Mhz.A00 == null) {
                    str = "gallery";
                } else {
                    str = "image";
                }
                int i3 = this.A00;
                if (obj2 != mbz) {
                    str2 = c5160Mhz.A06;
                } else if (c5160Mhz.A00 == null) {
                    str2 = "gallery";
                } else {
                    str2 = "image";
                }
                str3 = c5160Mhz.A04;
                if (str3 == null) {
                    str3 = "";
                }
                csz.A0n(str9);
                csz.A0o(str);
                N2B n2b2 = new N2B();
                n2b2.A02 = str9;
                n2b2.A03 = str;
                n2b2.A00 = i3;
                n2b2.A04 = str2;
                n2b2.A01 = str3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                inspirationViewModel7.A06(n2b2);
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            inspirationViewModel.A05(uri, abstractC4270MIt);
            InspirationViewModel inspirationViewModel8 = c3507LuB.A02;
            String str10 = this.A04;
            if (obj2 != mbz) {
                str = c5160Mhz.A08;
                if (str == null) {
                    str = "";
                }
            } else if (c5160Mhz.A00 == null) {
                str = "gallery";
            } else {
                str = "image";
            }
            int i4 = this.A00;
            if (obj2 != mbz) {
                str2 = c5160Mhz.A06;
            } else if (c5160Mhz.A00 == null) {
                str2 = "gallery";
            } else {
                str2 = "image";
            }
            str3 = c5160Mhz.A04;
            if (str3 == null) {
                str3 = "";
            }
            csz.A0n(str10);
            csz.A0o(str);
            N2B n2b3 = new N2B();
            n2b3.A02 = str10;
            n2b3.A03 = str;
            n2b3.A00 = i4;
            n2b3.A04 = str2;
            n2b3.A01 = str3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            inspirationViewModel8.A06(n2b3);
        }
        return Unit.INSTANCE;
    }
}
