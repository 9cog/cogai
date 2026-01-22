.class public final synthetic Lq3/nh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lq3/rh;

.field public final synthetic f:Lq3/gh;

.field public final synthetic g:Lq3/ed;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lq3/rh;Lq3/gh;Lq3/ed;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/nh;->e:Lq3/rh;

    iput-object p2, p0, Lq3/nh;->f:Lq3/gh;

    iput-object p3, p0, Lq3/nh;->g:Lq3/ed;

    iput-object p4, p0, Lq3/nh;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lq3/nh;->e:Lq3/rh;

    iget-object v1, p0, Lq3/nh;->f:Lq3/gh;

    iget-object v2, p0, Lq3/nh;->g:Lq3/ed;

    iget-object v3, p0, Lq3/nh;->h:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, Lq3/rh;->c(Lq3/gh;Lq3/ed;Ljava/lang/String;)V

    return-void
.end method
