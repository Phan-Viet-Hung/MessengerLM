package X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2461LcT extends DataClassSuper {
    public String A00;
    public String A01;

    public static final C2461LcT A00(Throwable th) {
        GraphQLError graphQLError;
        csz.A0n(th);
        if (!(th instanceof QNy) || (graphQLError = ((QNy) th).error) == null) {
            return null;
        }
        String str = graphQLError.summary;
        csz.A0Z(str);
        String str2 = graphQLError.description;
        csz.A0Z(str2);
        C2461LcT c2461LcT = new C2461LcT();
        c2461LcT.A01 = str;
        c2461LcT.A00 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2461LcT;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2461LcT) {
                C2461LcT c2461LcT = (C2461LcT) obj;
                if (!csz.areEqual(this.A01, c2461LcT.A01) || !csz.areEqual(this.A00, c2461LcT.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 18k.A0A(this.A01));
    }
}
