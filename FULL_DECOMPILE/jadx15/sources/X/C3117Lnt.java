package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3117Lnt extends 1NX {
    public emx A00;
    public Integer A01;
    public String A02;
    public String A03;
    public List A04;
    public java.util.Map A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;

    public 1Jx render(2Gk r15) {
        20X r13 = Fv3.A0S(r15, 0);
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A00;
        List list = this.A04;
        Function1 function1 = this.A06;
        Integer num = this.A01;
        Function1 function2 = this.A08;
        String str = this.A03;
        String str2 = this.A02;
        boolean z = this.A09;
        Function1 function3 = this.A07;
        java.util.Map map = this.A05;
        HqD.A1P(emxVar, list, function1, function2);
        csz.A0l(function3);
        csz.A0m(map);
        C3116Lns c3116Lns = new C3116Lns();
        c3116Lns.A00 = emxVar;
        c3116Lns.A04 = list;
        c3116Lns.A06 = function1;
        c3116Lns.A01 = num;
        c3116Lns.A08 = function2;
        c3116Lns.A03 = str;
        c3116Lns.A02 = str2;
        c3116Lns.A09 = z;
        c3116Lns.A07 = function3;
        c3116Lns.A05 = map;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ANS.A0Q(r13, c3116Lns, arrayListA0z, false);
    }
}
