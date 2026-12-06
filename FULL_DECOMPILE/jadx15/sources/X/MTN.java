package X;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTN {
    public static final C5689Mtx A00() throws Exception {
        try {
            Object objA0p = 7Bt.A0p(C4895MdQ.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineRegenerateMutation.BuilderForParams");
            return (C5689Mtx) objA0p;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }
}
