package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.Lcu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2486Lcu extends DataClassSuper {
    public final int A00;
    public final 6WD A01;
    public final 8eU A02;
    public final UAF A03;
    public final ThreadKey A04;
    public final NavigationTrigger A05;
    public final 2qm A06;
    public final User A07;
    public final Integer A08;
    public final 0V3 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final Context A0C;
    public final FbUserSession A0D;

    public C2486Lcu(Context context, 6WD r4, 8eU r5, UAF uaf, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, 2qm r10, User user, Integer num, int i, boolean z, boolean z2) {
        18m.A1C(context, navigationTrigger, user);
        csz.A0m(r5);
        this.A0D = fbUserSession;
        this.A0C = context;
        this.A05 = navigationTrigger;
        this.A07 = user;
        this.A0B = z;
        this.A04 = threadKey;
        this.A06 = r10;
        this.A0A = z2;
        this.A00 = i;
        this.A02 = r5;
        this.A03 = uaf;
        this.A01 = r4;
        this.A08 = num;
        this.A09 = 0Uz.A01(new HqV(this, 55));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2486Lcu) {
                C2486Lcu c2486Lcu = (C2486Lcu) obj;
                if (!csz.areEqual(this.A0D, c2486Lcu.A0D) || !csz.areEqual(this.A0C, c2486Lcu.A0C) || !csz.areEqual(this.A05, c2486Lcu.A05) || !csz.areEqual(this.A07, c2486Lcu.A07) || this.A0B != c2486Lcu.A0B || !csz.areEqual(this.A04, c2486Lcu.A04) || this.A06 != c2486Lcu.A06 || this.A0A != c2486Lcu.A0A || this.A00 != c2486Lcu.A00 || this.A02 != c2486Lcu.A02 || this.A03 != c2486Lcu.A03 || this.A01 != c2486Lcu.A01 || this.A08 != c2486Lcu.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = (((002.A05(this.A02, (2n6.A03(this.A0A, 002.A05(this.A06, (2n6.A03(this.A0B, 002.A05(this.A07, 002.A05(this.A05, 002.A05(this.A0C, 18k.A07(this.A0D))))) + 002.A04(this.A04)) * 31)) + this.A00) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A01)) * 31;
        Integer num = this.A08;
        return iA05 + (num != null ? AbstractC4491MRr.A00(num) : 0);
    }
}
