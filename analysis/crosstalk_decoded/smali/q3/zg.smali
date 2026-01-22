.class public final Lq3/zg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/k1;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lq3/zg;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/zg;->a:Lq3/k1;

    return-object p0
.end method


# virtual methods
.method public final b(Lq3/k1;)Lq3/zg;
    .locals 0

    iput-object p1, p0, Lq3/zg;->a:Lq3/k1;

    return-object p0
.end method

.method public final c()Lq3/bh;
    .locals 2

    new-instance v0, Lq3/bh;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/bh;-><init>(Lq3/zg;Lq3/ah;)V

    return-object v0
.end method
