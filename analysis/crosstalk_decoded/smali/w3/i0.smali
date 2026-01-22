.class final Lw3/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/i;


# instance fields
.field final synthetic a:Lw3/m;


# direct methods
.method constructor <init>(Lw3/m;)V
    .locals 0

    iput-object p1, p0, Lw3/i0;->a:Lw3/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    iget-object v0, p0, Lw3/i0;->a:Lw3/m;

    invoke-static {v0}, Lw3/m;->f(Lw3/m;)Lw3/l0;

    move-result-object v0

    invoke-virtual {v0}, Lw3/l0;->q()Z

    return-void
.end method
