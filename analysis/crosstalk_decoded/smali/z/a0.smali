.class public final synthetic Lz/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lz/e0;

.field public final synthetic f:Lz/e0$b;


# direct methods
.method public synthetic constructor <init>(Lz/e0;Lz/e0$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/a0;->e:Lz/e0;

    iput-object p2, p0, Lz/a0;->f:Lz/e0$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lz/a0;->e:Lz/e0;

    iget-object v1, p0, Lz/a0;->f:Lz/e0$b;

    invoke-static {v0, v1}, Lz/e0;->a(Lz/e0;Lz/e0$b;)V

    return-void
.end method
