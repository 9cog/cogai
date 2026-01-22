.class public final synthetic Lh0/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/a;


# instance fields
.field public final synthetic a:Lh0/u;

.field public final synthetic b:Lx/a1;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Lx/a1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/s;->a:Lh0/u;

    iput-object p2, p0, Lh0/s;->b:Lx/a1;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lh0/s;->a:Lh0/u;

    iget-object v1, p0, Lh0/s;->b:Lx/a1;

    check-cast p1, Lx/a1$a;

    invoke-static {v0, v1, p1}, Lh0/u;->l(Lh0/u;Lx/a1;Lx/a1$a;)V

    return-void
.end method
