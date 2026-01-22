.class public final synthetic Lq2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lq2/c;

.field public final synthetic f:Lk2/o;

.field public final synthetic g:Li2/h;

.field public final synthetic h:Lk2/i;


# direct methods
.method public synthetic constructor <init>(Lq2/c;Lk2/o;Li2/h;Lk2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq2/a;->e:Lq2/c;

    iput-object p2, p0, Lq2/a;->f:Lk2/o;

    iput-object p3, p0, Lq2/a;->g:Li2/h;

    iput-object p4, p0, Lq2/a;->h:Lk2/i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lq2/a;->e:Lq2/c;

    iget-object v1, p0, Lq2/a;->f:Lk2/o;

    iget-object v2, p0, Lq2/a;->g:Li2/h;

    iget-object v3, p0, Lq2/a;->h:Lk2/i;

    invoke-static {v0, v1, v2, v3}, Lq2/c;->b(Lq2/c;Lk2/o;Li2/h;Lk2/i;)V

    return-void
.end method
