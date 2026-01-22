.class public final synthetic Lf3/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# instance fields
.field public final synthetic a:Lf3/v;

.field public final synthetic b:Lf3/a;


# direct methods
.method public synthetic constructor <init>(Lf3/v;Lf3/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/o;->a:Lf3/v;

    iput-object p2, p0, Lf3/o;->b:Lf3/a;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lf3/w;

    check-cast p2, Lw3/m;

    new-instance v0, Lf3/r;

    iget-object v1, p0, Lf3/o;->a:Lf3/v;

    invoke-direct {v0, v1, p2}, Lf3/r;-><init>(Lf3/v;Lw3/m;)V

    invoke-virtual {p1}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lf3/i;

    iget-object p2, p0, Lf3/o;->b:Lf3/a;

    invoke-virtual {p1, v0, p2}, Lf3/i;->G1(Lf3/h;Lf3/a;)V

    return-void
.end method
