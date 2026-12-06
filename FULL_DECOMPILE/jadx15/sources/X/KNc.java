package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNc implements 5fh {
    public final /* synthetic */ I0n A00;
    public final /* synthetic */ Integer A01;

    public KNc(I0n i0n, Integer num) {
        this.A00 = i0n;
        this.A01 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    public final void ETK() throws 0S4 {
        5KX r6;
        ThreadKey threadKey;
        CommunityExtraData communityExtraDataA1j;
        String str;
        String str2;
        I0n i0n = this.A00;
        i0n.A0M = true;
        I0n.A05(i0n);
        if (i0n.A00 < i0n.A0I.size()) {
            K5e k5e = (K5e) 19I.A0F(i0n.A0W);
            FbUserSession fbUserSession = i0n.A02;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
            } else {
                ArrayList arrayList = i0n.A0I;
                List listSubList = arrayList.subList(i0n.A00, arrayList.size());
                csz.A0a(listSubList);
                ArrayList arrayListA02 = 39B.A02(listSubList);
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    HqF.A10(arrayListA02, it);
                }
                k5e.A07(fbUserSession, arrayListA02, i0n.A00);
                i0n.A00 = i0n.A0I.size();
                190.A03(115226);
                if (i0n.A02 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    r6 = i0n.A03;
                    if (r6 == null) {
                        Fv3.A1C();
                    } else {
                        threadKey = i0n.A0B;
                        if (threadKey == null) {
                            communityExtraDataA1j = i0n.A1j();
                            if (communityExtraDataA1j != null) {
                                str = communityExtraDataA1j.A07;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            str2 = i0n.A0H;
                            if (str2 != null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            Integer num = this.A01;
                            Community community = i0n.A07;
                            I0z.A02(r6, community != null ? community.A0M : null, threadKey, num, str, str2, 001.A0z(), 001.A0z(), false);
                            return;
                        }
                        HqA.A11();
                    }
                }
            }
        } else {
            i0n.A00 = i0n.A0I.size();
            190.A03(115226);
            if (i0n.A02 == null) {
                csz.A0x("fbUserSession");
            } else {
                r6 = i0n.A03;
                if (r6 == null) {
                    Fv3.A1C();
                } else {
                    threadKey = i0n.A0B;
                    if (threadKey == null) {
                        communityExtraDataA1j = i0n.A1j();
                        if (communityExtraDataA1j != null) {
                            str = communityExtraDataA1j.A07;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        str2 = i0n.A0H;
                        if (str2 != null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        Integer num2 = this.A01;
                        Community community2 = i0n.A07;
                        I0z.A02(r6, community2 != null ? community2.A0M : null, threadKey, num2, str, str2, 001.A0z(), 001.A0z(), false);
                        return;
                    }
                    HqA.A11();
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
