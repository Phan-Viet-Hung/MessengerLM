package X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ll6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2944Ll6 extends 1NX {
    public NotesAudienceControlType A00;
    public List A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;

    public 1Jx render(2Gk r17) {
        20X r2 = Fv3.A0S(r17, 0);
        1PS r0 = r17.A0D;
        1Rt r6 = 2QL.A0Q(2H1.A0C(2H1.A0R(r2, 1S9.A06(AbstractC1602L6v.A0G(4MF.A01(r0), 69D.A0W))), 2J6.A0D()), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A01;
        NotesAudienceControlType notesAudienceControlType = this.A00;
        Function1 function1 = this.A04;
        Function0 function0 = this.A03;
        Function0 function2 = this.A02;
        7Bs.A17(0, list, function1, function0);
        C2943Ll5 c2943Ll5 = new C2943Ll5();
        c2943Ll5.A01 = list;
        c2943Ll5.A00 = notesAudienceControlType;
        c2943Ll5.A04 = function1;
        c2943Ll5.A03 = function0;
        c2943Ll5.A02 = function2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2943Ll5);
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
