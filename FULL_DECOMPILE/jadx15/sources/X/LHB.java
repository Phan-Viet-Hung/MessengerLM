package X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHB extends AbstractC3495Ltz {
    public C4301MJy A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r11, MM5 mm5) throws 0Up {
        ME9 me9;
        String str;
        csz.A0q(r11, 0);
        csz.A0q(mm5, 1);
        1PS r2 = r11.A0D;
        C1810LGc c1810LGc = new C1810LGc(r2);
        ME2 me2 = ME2.A03;
        c1810LGc.A01 = me2;
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            me9 = ME9.GENERAL_ERROR;
        } else if (iIntValue == 1) {
            me9 = ME9.NETWORK_ERROR;
        } else if (iIntValue == 2) {
            me9 = ME9.NOT_FOUND_ERROR;
        } else {
            if (iIntValue != 3) {
                throw 18k.A1A();
            }
            me9 = ME9.PERMISSION_ERROR;
        }
        c1810LGc.A02 = me9;
        C4301MJy c4301MJy = this.A00;
        String str2 = c4301MJy.A00;
        if (str2 == null) {
            str = null;
            c1810LGc.A04 = new 2LP((1PS) null, (Function0) null, c4301MJy.A01);
        } else {
            LGJ lgj = new LGJ(r2);
            lgj.A0a(str2);
            str = null;
            lgj.A07 = new 2LP((1PS) null, (Function0) null, c4301MJy.A01);
            if (this.A01.intValue() == 3) {
                lgj.A05 = MEC.A04;
            }
            lgj.A04 = MDy.A02;
            lgj.A06 = EnumC4139MDi.A02;
            C4277MJa c4277MJa = new C4277MJa();
            c4277MJa.A00 = lgj;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1810LGc.A03 = c4277MJa;
        }
        int iIntValue2 = this.A01.intValue();
        if (iIntValue2 == 3) {
            me2 = ME2.A04;
        } else if (iIntValue2 != 0) {
            if (iIntValue2 == 1) {
                me2 = ME2.A05;
            } else {
                if (iIntValue2 != 2) {
                    throw 18k.A1A();
                }
                me2 = ME2.A02;
            }
        }
        c1810LGc.A01 = me2;
        c1810LGc.A07 = str;
        c1810LGc.A06 = this.A04;
        c1810LGc.A05 = this.A03;
        return c1810LGc.A0D(CallerContext.A08);
    }
}
