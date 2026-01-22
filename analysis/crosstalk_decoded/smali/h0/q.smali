.class public final synthetic Lh0/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/u;

.field public final synthetic f:Ljava/lang/Runnable;

.field public final synthetic g:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/q;->e:Lh0/u;

    iput-object p2, p0, Lh0/q;->f:Ljava/lang/Runnable;

    iput-object p3, p0, Lh0/q;->g:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lh0/q;->e:Lh0/u;

    iget-object v1, p0, Lh0/q;->f:Ljava/lang/Runnable;

    iget-object v2, p0, Lh0/q;->g:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Lh0/u;->m(Lh0/u;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method
