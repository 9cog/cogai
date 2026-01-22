.class final Lp8/m;
.super Li8/g0;
.source "SourceFile"


# static fields
.field public static final g:Lp8/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp8/m;

    invoke-direct {v0}, Lp8/m;-><init>()V

    sput-object v0, Lp8/m;->g:Lp8/m;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Li8/g0;-><init>()V

    return-void
.end method


# virtual methods
.method public P(Lq7/g;Ljava/lang/Runnable;)V
    .locals 2

    sget-object p1, Lp8/c;->m:Lp8/c;

    sget-object v0, Lp8/l;->h:Lp8/i;

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1}, Lp8/f;->T(Ljava/lang/Runnable;Lp8/i;Z)V

    return-void
.end method

.method public R(I)Li8/g0;
    .locals 1

    invoke-static {p1}, Ln8/p;->a(I)V

    sget v0, Lp8/l;->d:I

    if-lt p1, v0, :cond_0

    return-object p0

    :cond_0
    invoke-super {p0, p1}, Li8/g0;->R(I)Li8/g0;

    move-result-object p1

    return-object p1
.end method
