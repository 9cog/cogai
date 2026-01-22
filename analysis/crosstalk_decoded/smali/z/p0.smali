.class public final synthetic Lz/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lz/r0;

.field public final synthetic f:Lz/i0;


# direct methods
.method public synthetic constructor <init>(Lz/r0;Lz/i0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/p0;->e:Lz/r0;

    iput-object p2, p0, Lz/p0;->f:Lz/i0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lz/p0;->e:Lz/r0;

    iget-object v1, p0, Lz/p0;->f:Lz/i0;

    invoke-static {v0, v1}, Lz/r0;->c(Lz/r0;Lz/i0;)V

    return-void
.end method
