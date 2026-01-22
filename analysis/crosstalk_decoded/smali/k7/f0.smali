.class public final Lk7/f0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final synthetic a:[Lf8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lf8/h<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final b:Lb8/a;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    const/4 v0, 0x1

    new-array v1, v0, [Lf8/h;

    new-instance v2, Lkotlin/jvm/internal/q;

    const-class v3, Lk7/f0;

    const-string v4, "sharedPreferencesDataStore"

    const-string v5, "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    invoke-direct {v2, v3, v4, v5, v0}, Lkotlin/jvm/internal/q;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v2}, Lkotlin/jvm/internal/u;->e(Lkotlin/jvm/internal/p;)Lf8/g;

    move-result-object v0

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, Lk7/f0;->a:[Lf8/h;

    const-string v3, "FlutterSharedPreferences"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lh1/a;->b(Ljava/lang/String;Lg1/b;Ly7/l;Li8/j0;ILjava/lang/Object;)Lb8/a;

    move-result-object v0

    sput-object v0, Lk7/f0;->b:Lb8/a;

    return-void
.end method

.method public static final synthetic a(Landroid/content/Context;)Lf1/f;
    .locals 0

    invoke-static {p0}, Lk7/f0;->b(Landroid/content/Context;)Lf1/f;

    move-result-object p0

    return-object p0
.end method

.method private static final b(Landroid/content/Context;)Lf1/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lf1/f<",
            "Li1/d;",
            ">;"
        }
    .end annotation

    sget-object v0, Lk7/f0;->b:Lb8/a;

    sget-object v1, Lk7/f0;->a:[Lf8/h;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, Lb8/a;->a(Ljava/lang/Object;Lf8/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lf1/f;

    return-object p0
.end method
