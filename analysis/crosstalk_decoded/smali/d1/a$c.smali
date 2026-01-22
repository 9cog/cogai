.class Ld1/a$c;
.super Lx0/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic b:Ld1/a;


# direct methods
.method constructor <init>(Ld1/a;)V
    .locals 0

    iput-object p1, p0, Ld1/a$c;->b:Ld1/a;

    invoke-direct {p0}, Lx0/r;-><init>()V

    return-void
.end method


# virtual methods
.method public b(I)Lx0/n;
    .locals 1

    iget-object v0, p0, Ld1/a$c;->b:Ld1/a;

    invoke-virtual {v0, p1}, Ld1/a;->H(I)Lx0/n;

    move-result-object p1

    invoke-static {p1}, Lx0/n;->Z(Lx0/n;)Lx0/n;

    move-result-object p1

    return-object p1
.end method

.method public d(I)Lx0/n;
    .locals 1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Ld1/a$c;->b:Ld1/a;

    iget p1, p1, Ld1/a;->k:I

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ld1/a$c;->b:Ld1/a;

    iget p1, p1, Ld1/a;->l:I

    :goto_0
    const/high16 v0, -0x80000000

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    invoke-virtual {p0, p1}, Ld1/a$c;->b(I)Lx0/n;

    move-result-object p1

    return-object p1
.end method

.method public f(IILandroid/os/Bundle;)Z
    .locals 1

    iget-object v0, p0, Ld1/a$c;->b:Ld1/a;

    invoke-virtual {v0, p1, p2, p3}, Ld1/a;->P(IILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
