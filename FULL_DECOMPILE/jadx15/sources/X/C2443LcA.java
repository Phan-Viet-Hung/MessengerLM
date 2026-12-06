package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.transport.gen.SignalingProtocolParams;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LcA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2443LcA extends DataClassSuper {
    public AudioStateManagerProxy A00;
    public CVn A01;
    public MetaAiVoiceStateProxy A02;
    public SignalingProtocolParams A03;
    public BWj A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public List A0C;
    public List A0D;
    public List A0E;
    public List A0F;
    public Function0 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2443LcA) {
                C2443LcA c2443LcA = (C2443LcA) obj;
                if (!csz.areEqual(this.A09, c2443LcA.A09) || !csz.areEqual(this.A0A, c2443LcA.A0A) || !csz.areEqual(this.A0B, c2443LcA.A0B) || !csz.areEqual(this.A02, c2443LcA.A02) || !csz.areEqual(this.A0G, c2443LcA.A0G) || !csz.areEqual(this.A04, c2443LcA.A04) || !csz.areEqual(this.A05, c2443LcA.A05) || !csz.areEqual(this.A06, c2443LcA.A06) || !csz.areEqual(this.A08, c2443LcA.A08) || !csz.areEqual(this.A07, c2443LcA.A07) || !csz.areEqual(this.A0C, c2443LcA.A0C) || !csz.areEqual(this.A0F, c2443LcA.A0F) || !csz.areEqual(this.A0H, c2443LcA.A0H) || this.A0L != c2443LcA.A0L || this.A0J != c2443LcA.A0J || !csz.areEqual(this.A0D, c2443LcA.A0D) || !csz.areEqual(this.A00, c2443LcA.A00) || !csz.areEqual(this.A0E, c2443LcA.A0E) || !csz.areEqual(this.A03, c2443LcA.A03) || !csz.areEqual(this.A01, c2443LcA.A01) || this.A0K != c2443LcA.A0K || this.A0M != c2443LcA.A0M || !csz.areEqual(this.A0I, c2443LcA.A0I)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A0I, 2n6.A03(this.A0M, 2n6.A03(this.A0K, 002.A05(this.A01, (((((((((2n6.A03(this.A0J, 2n6.A03(this.A0L, 002.A05(this.A0H, (((((((((((002.A05(this.A04, 002.A05(this.A0G, 002.A05(this.A02, 002.A06(this.A0B, 002.A06(this.A0A, 18k.A0A(this.A09)))))) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A0C)) * 31) + 002.A04(this.A0F)) * 31))) + 2n6.A00()) * 31) + 002.A04(this.A0D)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A0E)) * 31) + 18l.A04(this.A03)) * 31))));
    }
}
