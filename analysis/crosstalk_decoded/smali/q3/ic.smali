.class public final Lq3/ic;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/jc;

.field private b:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic c(Lq3/ic;)Lq3/jc;
    .locals 0

    iget-object p0, p0, Lq3/ic;->a:Lq3/jc;

    return-object p0
.end method

.method static bridge synthetic e(Lq3/ic;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lq3/ic;->b:Ljava/lang/Integer;

    return-object p0
.end method


# virtual methods
.method public final a(Lq3/jc;)Lq3/ic;
    .locals 0

    iput-object p1, p0, Lq3/ic;->a:Lq3/jc;

    return-object p0
.end method

.method public final b(Ljava/lang/Integer;)Lq3/ic;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lq3/ic;->b:Ljava/lang/Integer;

    return-object p0
.end method

.method public final d()Lq3/lc;
    .locals 2

    new-instance v0, Lq3/lc;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/lc;-><init>(Lq3/ic;Lq3/kc;)V

    return-object v0
.end method
