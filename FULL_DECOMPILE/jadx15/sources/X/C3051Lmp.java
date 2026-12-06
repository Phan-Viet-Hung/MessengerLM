package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3051Lmp extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1Rt A02;
    public NTT A03;
    public C5209Mjl A04;
    public VlK A05;
    public Function1 A06;

    public 1Jx render(2Gk r23) {
        1PS r0 = Fv3.A0N(r23);
        2Ib r8 = 2IW.A00(r0);
        FbUserSession fbUserSession = this.A01;
        NTT ntt = this.A03;
        C5209Mjl c5209Mjl = this.A04;
        Context context = r0.A0B;
        ImmutableMap immutableMapCog = this.A05.Cog();
        Fv6.A1X(fbUserSession, context, immutableMapCog);
        int iA00 = 0AL.A00(context, 14.0f);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add(context.getString(2132036134));
        Set setEntrySet = immutableMapCog.entrySet();
        csz.A0a(setEntrySet);
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(it);
            csz.A0p(entryA1A);
            Reaction reaction = (Reaction) entryA1A.getKey();
            Integer num = (Integer) entryA1A.getValue();
            csz.A0p(reaction);
            csz.A0p(num);
            Drawable drawableCoZ = ((Vua) 1DJ.A06(fbUserSession, 65905)).CoZ(context, reaction);
            if (drawableCoZ == null) {
                2RW r14 = (4O7) 18k.A0n(c5209Mjl.A00);
                String str = reaction.A01;
                drawableCoZ = r14.BaN(str, B69.A00);
                if (drawableCoZ == null) {
                    drawableCoZ = new LAL(str, iA00);
                }
            }
            drawableCoZ.setBounds(0, 0, iA00, iA00);
            String strA00 = 0Ll.A00(18l.A0A(context), num, 1000, true, true, false);
            String str2 = reaction.A01;
            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(Clk.A00(drawableCoZ, str2, str2));
            spannableStringBuilderA0A.append((CharSequence) 0SF.A0b("  ", strA00));
            builder.add(spannableStringBuilderA0A);
        }
        ImmutableList immutableListA00 = 393.A00(builder);
        int iA03 = Fv5.A03(r23, 2132410391);
        int i = this.A00;
        EnumC4076MAw enumC4076MAw = EnumC4076MAw.CENTERED;
        Function1 function1 = this.A06;
        2LP r1 = function1 != null ? new 2LP((1PS) null, (Function0) null, C1612L7f.A03(function1, 21)) : null;
        csz.A0o(ntt);
        C3399LsR c3399LsR = new C3399LsR();
        c3399LsR.A02 = fbUserSession;
        c3399LsR.A04 = ntt;
        c3399LsR.A00 = i;
        c3399LsR.A01 = iA03;
        c3399LsR.A06 = immutableListA00;
        c3399LsR.A05 = enumC4076MAw;
        c3399LsR.A03 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r8.A24(c3399LsR);
        2Ii.A00(r8, this.A02);
        return r8.A23();
    }
}
