.class public final Lq3/vd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/dd;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lq3/vd;)Lq3/dd;
    .locals 0

    iget-object p0, p0, Lq3/vd;->a:Lq3/dd;

    return-object p0
.end method


# virtual methods
.method public final b(Lq3/dd;)Lq3/vd;
    .locals 0

    iput-object p1, p0, Lq3/vd;->a:Lq3/dd;

    return-object p0
.end method

.method public final c()Lq3/xd;
    .locals 2

    new-instance v0, Lq3/xd;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/xd;-><init>(Lq3/vd;Lq3/wd;)V

    return-object v0
.end method
