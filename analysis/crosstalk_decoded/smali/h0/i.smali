.class public final synthetic Lh0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/u;

.field public final synthetic f:Lh0/u$b;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Lh0/u$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/i;->e:Lh0/u;

    iput-object p2, p0, Lh0/i;->f:Lh0/u$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lh0/i;->e:Lh0/u;

    iget-object v1, p0, Lh0/i;->f:Lh0/u$b;

    invoke-static {v0, v1}, Lh0/u;->k(Lh0/u;Lh0/u$b;)V

    return-void
.end method
