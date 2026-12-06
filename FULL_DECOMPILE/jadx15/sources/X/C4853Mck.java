package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4853Mck {
    public final String A00;
    public final List A01;

    public C4853Mck(String str, List list) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = list;
    }

    public final List A00() {
        C4834McQ c4834McQ;
        Uri uri;
        List<AbstractC4347MLs> list = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        for (AbstractC4347MLs abstractC4347MLs : list) {
            if ((abstractC4347MLs instanceof C3984M7h) && (uri = (c4834McQ = ((C3984M7h) abstractC4347MLs).A00).A00) != null) {
                String str = c4834McQ.A0A;
                Integer num = 0Rv.A00;
                List listSingletonList = Collections.singletonList(new C4805Mbw(uri, num, num, str, c4834McQ.A08));
                csz.A0n(listSingletonList);
                C5240MkM c5240MkM = new C5240MkM();
                c5240MkM.A00 = listSingletonList;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c5240MkM);
            }
        }
        return arrayListA0z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4853Mck) {
                C4853Mck c4853Mck = (C4853Mck) obj;
                if (!this.A00.equals(c4853Mck.A00) || !this.A01.equals(c4853Mck.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", richTextEntities=", 001.A0w("RichTextParams(text=", this.A00));
    }
}
