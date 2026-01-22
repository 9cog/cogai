.class Ld1/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld1/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld1/b$b<",
        "Ll0/h<",
        "Lx0/n;",
        ">;",
        "Lx0/n;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ll0/h;

    invoke-virtual {p0, p1, p2}, Ld1/a$b;->c(Ll0/h;I)Lx0/n;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Ll0/h;

    invoke-virtual {p0, p1}, Ld1/a$b;->d(Ll0/h;)I

    move-result p1

    return p1
.end method

.method public c(Ll0/h;I)Lx0/n;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll0/h<",
            "Lx0/n;",
            ">;I)",
            "Lx0/n;"
        }
    .end annotation

    invoke-virtual {p1, p2}, Ll0/h;->p(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lx0/n;

    return-object p1
.end method

.method public d(Ll0/h;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll0/h<",
            "Lx0/n;",
            ">;)I"
        }
    .end annotation

    invoke-virtual {p1}, Ll0/h;->n()I

    move-result p1

    return p1
.end method
