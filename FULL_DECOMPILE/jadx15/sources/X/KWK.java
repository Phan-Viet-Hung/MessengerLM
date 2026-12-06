package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWK implements InterfaceC0710KoN {
    public 19I A00;
    public InterfaceC0808Kpy A01;
    public Jzf A02;
    public String A03;

    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        Iqh iqh = (Iqh) obj;
        csz.A0q(iqh, 0);
        String str = this.A03;
        Jzf jzf = this.A02;
        Context context = jzf.A00;
        FbUserSession fbUserSession = jzf.A03;
        ThreadSettingsParams threadSettingsParams = jzf.A0C;
        ThreadKey threadKey = threadSettingsParams.A01;
        Capabilities capabilities = iqh.A07;
        ThreadSummary threadSummary = iqh.A00;
        1nH r2 = iqh.A08;
        Iq5 iq5 = iqh.A09;
        0YG r3 = jzf.A02;
        User user = iqh.A04;
        ImmutableList immutableList = iqh.A0A;
        InterfaceC0752Kp3 interfaceC0752Kp3 = jzf.A07;
        InterfaceC0751Kp2 interfaceC0751Kp2 = jzf.A06;
        InterfaceC0753Kp4 interfaceC0753Kp4 = jzf.A09;
        InterfaceC0808Kpy interfaceC0808Kpy = this.A01;
        Object objA0F = 19I.A0F(this.A00);
        String str2 = threadSettingsParams.A04;
        List list = iqh.A0G;
        fum fumVar = iqh.A0H;
        List list2 = iqh.A0E;
        Boolean bool = iqh.A0B;
        boolean z = iqh.A0J;
        Boolean bool2 = iqh.A0C;
        Boolean bool3 = iqh.A0D;
        List list3 = iqh.A0F;
        boolean z2 = iqh.A0K;
        JR8 jr8 = iqh.A01;
        boolean z3 = iqh.A0I;
        Jiy jiy = jzf.A08;
        391 r1 = jzf.A04;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        Boolean boolValueOf3 = Boolean.valueOf(z3);
        Object[] objArr = new Object[29];
        System.arraycopy(new Object[]{context, fbUserSession, threadKey, capabilities, threadSummary, r2, iq5, r3, user, immutableList, interfaceC0752Kp3, interfaceC0751Kp2, interfaceC0753Kp4, interfaceC0808Kpy, objA0F, str2, list, fumVar, list2, bool, boolValueOf, bool2, bool3, list3, boolValueOf2, jr8, boolValueOf3}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{jiy, r1}, 0, objArr, 27, 2);
        String strA00 = 18j.A00(1935);
        csz.A0o(str);
        Jfw jfw = (Jfw) 1c4.A00(strA00, str, objArr);
        ArrayList arrayListA0z = 001.A0z();
        InterfaceC0785Kpa interfaceC0785Kpa = jfw.A00;
        String[] strArrCLw = interfaceC0785Kpa.CLw();
        csz.A0a(strArrCLw);
        for (String str3 : strArrCLw) {
            IsO isODZp = interfaceC0785Kpa.DZp(str3);
            if (isODZp != null) {
                arrayListA0z.add(isODZp);
            } else {
                InterfaceC0688Ko1 interfaceC0688Ko1Cw8 = interfaceC0785Kpa.Cw8(str3);
                if (interfaceC0688Ko1Cw8 != null) {
                    isODZp = new IsO(interfaceC0688Ko1Cw8);
                    arrayListA0z.add(isODZp);
                } else {
                    ImmutableList<InterfaceC0688Ko1> immutableListCwF = interfaceC0785Kpa.CwF(str3);
                    if (immutableListCwF != null) {
                        ArrayList arrayListA02 = 39B.A02(immutableListCwF);
                        for (InterfaceC0688Ko1 interfaceC0688Ko1 : immutableListCwF) {
                            csz.A0p(interfaceC0688Ko1);
                            arrayListA02.add(new IsO(interfaceC0688Ko1));
                        }
                        arrayListA0z.addAll(arrayListA02);
                    }
                }
            }
        }
        return arrayListA0z;
    }
}
