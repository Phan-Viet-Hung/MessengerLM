package X;

import com.facebook.graphql.enums.EnumHelper;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Deprecated;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(level = 0V8.A04, message = "Minimal GraphQL models are superseded by Pando. Pando-generated models extend `BaseGraphQLModel` and read through a `GraphQLData` tree rather than a raw `JSONObject`.")
public abstract class L76 {
    public static Exception A02;
    public final JSONObject A00;
    public final JSONObject A01;

    public L76(JSONObject jSONObject) {
        this.A00 = jSONObject;
        this.A01 = jSONObject;
    }

    public static LMP A00(L76 l76, Class cls, String str) {
        L76 l76A05 = l76.A05(cls, str);
        if (l76A05 != null) {
            return new LMP(l76A05.A00);
        }
        return null;
    }

    public static ImmutableList A01(Class cls, String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        try {
            Constructor constructor = cls.getConstructor(JSONObject.class);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    try {
                        builder.add(constructor.newInstance(jSONObjectOptJSONObject));
                    } catch (InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            return builder.build();
        } catch (IllegalAccessException | NoSuchMethodException unused2) {
            return ImmutableList.of();
        }
    }

    @NeverInline
    public final double A03(String str) {
        JSONObject jSONObject = this.A00;
        if (jSONObject.isNull(str)) {
            return 0.0d;
        }
        return jSONObject.optDouble(str);
    }

    @NeverInline
    public final long A04(String str) {
        String str2;
        Long lA1T;
        JSONObject jSONObject = this.A00;
        Object objOpt = jSONObject.opt(str);
        return (!(objOpt instanceof String) || (str2 = (String) objOpt) == null || (lA1T = Skh.A1T(str2, 10)) == null) ? jSONObject.optLong(str) : lA1T.longValue();
    }

    public final L76 A05(Class cls, String str) {
        JSONObject jSONObjectOptJSONObject = this.A00.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return (L76) cls.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            A02 = e;
            return null;
        }
    }

    @NeverInline
    public final L76 A06(Class cls, String str) {
        L76 l76A05 = A05(cls, str);
        if (l76A05 != null) {
            return l76A05;
        }
        throw 001.A0P();
    }

    public final ImmutableList A07(String str) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ImmutableList.Builder builderA0q = 7Br.A0q();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            builderA0q.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
        }
        return builderA0q.build();
    }

    @NeverInline
    public final ImmutableList A08(String str) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ImmutableList.Builder builderA0q = 7Br.A0q();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            builderA0q.add(jSONArrayOptJSONArray.optString(i));
        }
        return builderA0q.build();
    }

    public final ImmutableList A09(String str, Class cls) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        try {
            Constructor constructor = cls.getConstructor(JSONObject.class);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    try {
                        builder.add(constructor.newInstance(jSONObjectOptJSONObject));
                    } catch (InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            return builder.build();
        } catch (IllegalAccessException | NoSuchMethodException unused2) {
            return ImmutableList.of();
        }
    }

    @NeverInline
    public final ImmutableList A0A(String str, Class cls) {
        ImmutableList immutableListA09 = A09(str, cls);
        return immutableListA09 == null ? ImmutableList.of() : immutableListA09;
    }

    public final ImmutableList A0B(String str, Enum r7) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ImmutableList.Builder builderA0q = 7Br.A0q();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            Enum enumA01 = EnumHelper.A01(jSONArrayOptJSONArray.optString(i), r7);
            csz.A0a(enumA01);
            builderA0q.add(enumA01);
        }
        return builderA0q.build();
    }

    @NeverInline
    public final Enum A0C(String str, Enum r3) {
        Enum enumA01 = EnumHelper.A01(this.A00.optString(str), r3);
        csz.A0a(enumA01);
        return enumA01;
    }

    public final Enum A0D(String str, Enum r4) {
        JSONObject jSONObject = this.A00;
        if (jSONObject.isNull(str)) {
            return null;
        }
        return EnumHelper.A01(jSONObject.optString(str), r4);
    }

    public final String A0E(String str) {
        JSONObject jSONObject = this.A00;
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    public final String A0F(String str) {
        String strOptString = this.A00.optString(str);
        csz.A0a(strOptString);
        return strOptString;
    }

    public final boolean A0G(String str) {
        JSONObject jSONObject = this.A00;
        return jSONObject.optBoolean(str, jSONObject.optInt(str) == 1);
    }
}
