.class public final Li1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Li1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li1/c;

    invoke-direct {v0}, Li1/c;-><init>()V

    sput-object v0, Li1/c;->a:Li1/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lg1/b;Ljava/util/List;Li8/j0;Ly7/a;)Lf1/f;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg1/b<",
            "Li1/d;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lf1/d<",
            "Li1/d;",
            ">;>;",
            "Li8/j0;",
            "Ly7/a<",
            "+",
            "Ljava/io/File;",
            ">;)",
            "Lf1/f<",
            "Li1/d;",
            ">;"
        }
    .end annotation

    const-string v0, "migrations"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "produceFile"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lf1/g;->a:Lf1/g;

    sget-object v2, Li1/h;->a:Li1/h;

    new-instance v6, Li1/c$a;

    invoke-direct {v6, p4}, Li1/c$a;-><init>(Ly7/a;)V

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-virtual/range {v1 .. v6}, Lf1/g;->a(Lf1/k;Lg1/b;Ljava/util/List;Li8/j0;Ly7/a;)Lf1/f;

    move-result-object p1

    new-instance p2, Li1/b;

    invoke-direct {p2, p1}, Li1/b;-><init>(Lf1/f;)V

    return-object p2
.end method
