package com.facebook.fds.textinput;

import X.001;
import X.0Up;
import X.18k;
import X.1Jx;
import X.1PS;
import X.2Gk;
import X.2LP;
import X.AbstractC3495Ltz;
import X.C1813LGf;
import X.MI3;
import X.MM5;
import X.MR3;
import X.MYQ;
import X.QJa;
import X.csz;
import X.iRE;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSTextInput extends AbstractC3495Ltz {
    public int A00;
    public int A01;
    public MYQ A02;
    public CharSequence A03;
    public CharSequence A04;
    public Integer A05;
    public Function1 A06;
    public boolean A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r12, MM5 mm5) throws 0Up {
        MI3 mi3;
        csz.A0q(r12, 0);
        C1813LGf c1813LGfA00 = MR3.A00(r12.A0D);
        c1813LGfA00.A05 = this.A04;
        c1813LGfA00.A04 = this.A03;
        c1813LGfA00.A06 = null;
        int iIntValue = this.A05.intValue();
        if (iIntValue == 0) {
            mi3 = MI3.A02;
        } else if (iIntValue == 1) {
            mi3 = MI3.A04;
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            mi3 = MI3.A03;
        }
        c1813LGfA00.A00 = mi3;
        MYQ myq = this.A02;
        if (myq == null) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            QJa qJa = QJa.A00;
            myq = new MYQ();
            myq.A00 = 1;
            myq.A01 = truncateAt;
            myq.A02 = qJa;
            myq.A03 = qJa;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        int i = this.A01;
        int i2 = this.A00;
        ArrayList arrayListA0z = 001.A0z();
        int i3 = myq.A00;
        if (i3 < 1) {
            i3 = 1;
        }
        if (i < 1) {
            i = 1;
        }
        if (i2 < 1) {
            i2 = Integer.MAX_VALUE;
        }
        TextUtils.TruncateAt truncateAt2 = myq.A01;
        List list = myq.A02;
        List list2 = myq.A03;
        csz.A0q(list2, 0);
        arrayListA0z.addAll(list2);
        iRE ire = new iRE();
        ire.A00 = i3;
        ire.A06 = false;
        ire.A01 = i2;
        ire.A02 = i;
        ire.A04 = list;
        ire.A03 = truncateAt2;
        ire.A05 = arrayListA0z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1813LGfA00.A02 = ire;
        Function1 function1 = this.A06;
        c1813LGfA00.A03 = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
        c1813LGfA00.A08 = !this.A07;
        return c1813LGfA00.A0D(CallerContext.A08);
    }
}
