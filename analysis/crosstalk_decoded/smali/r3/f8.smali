.class public final Lr3/f8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lr3/ma;

.field private b:Lr3/e8;

.field private c:Lr3/z7;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lr3/f8;)Lr3/z7;
    .locals 0

    iget-object p0, p0, Lr3/f8;->c:Lr3/z7;

    return-object p0
.end method

.method static bridge synthetic b(Lr3/f8;)Lr3/e8;
    .locals 0

    iget-object p0, p0, Lr3/f8;->b:Lr3/e8;

    return-object p0
.end method

.method static bridge synthetic g(Lr3/f8;)Lr3/ma;
    .locals 0

    iget-object p0, p0, Lr3/f8;->a:Lr3/ma;

    return-object p0
.end method


# virtual methods
.method public final c(Lr3/e8;)Lr3/f8;
    .locals 0

    iput-object p1, p0, Lr3/f8;->b:Lr3/e8;

    return-object p0
.end method

.method public final d(Lr3/z7;)Lr3/f8;
    .locals 0

    iput-object p1, p0, Lr3/f8;->c:Lr3/z7;

    return-object p0
.end method

.method public final e(Lr3/ma;)Lr3/f8;
    .locals 0

    iput-object p1, p0, Lr3/f8;->a:Lr3/ma;

    return-object p0
.end method

.method public final f()Lr3/h8;
    .locals 2

    new-instance v0, Lr3/h8;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lr3/h8;-><init>(Lr3/f8;Lr3/g8;)V

    return-object v0
.end method
