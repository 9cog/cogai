.class final Lk8/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li8/o2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final e:Li8/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final synthetic f:Li8/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final a()Li8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li8/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lk8/b$b;->e:Li8/l;

    return-object v0
.end method

.method public e(Ln8/e0;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln8/e0<",
            "*>;I)V"
        }
    .end annotation

    iget-object v0, p0, Lk8/b$b;->f:Li8/m;

    invoke-virtual {v0, p1, p2}, Li8/m;->e(Ln8/e0;I)V

    return-void
.end method
