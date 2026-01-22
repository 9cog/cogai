.class public final Lf1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lf1/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf1/g;

    invoke-direct {v0}, Lf1/g;-><init>()V

    sput-object v0, Lf1/g;->a:Lf1/g;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lf1/k;Lg1/b;Ljava/util/List;Li8/j0;Ly7/a;)Lf1/f;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lf1/k<",
            "TT;>;",
            "Lg1/b<",
            "TT;>;",
            "Ljava/util/List<",
            "+",
            "Lf1/d<",
            "TT;>;>;",
            "Li8/j0;",
            "Ly7/a<",
            "+",
            "Ljava/io/File;",
            ">;)",
            "Lf1/f<",
            "TT;>;"
        }
    .end annotation

    const-string p2, "serializer"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "migrations"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "scope"

    invoke-static {p4, p2}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "produceFile"

    invoke-static {p5, p2}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lg1/a;

    invoke-direct {v4}, Lg1/a;-><init>()V

    sget-object p2, Lf1/e;->a:Lf1/e$a;

    invoke-virtual {p2, p3}, Lf1/e$a;->b(Ljava/util/List;)Ly7/p;

    move-result-object p2

    invoke-static {p2}, Lp7/l;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance p2, Lf1/m;

    move-object v0, p2

    move-object v1, p5

    move-object v2, p1

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lf1/m;-><init>(Ly7/a;Lf1/k;Ljava/util/List;Lf1/b;Li8/j0;)V

    return-object p2
.end method
