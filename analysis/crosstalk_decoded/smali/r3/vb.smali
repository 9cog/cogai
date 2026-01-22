.class public final synthetic Lr3/vb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lr3/wb;

.field public final synthetic f:Lr3/ob;

.field public final synthetic g:Lr3/e8;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lr3/wb;Lr3/ob;Lr3/e8;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr3/vb;->e:Lr3/wb;

    iput-object p2, p0, Lr3/vb;->f:Lr3/ob;

    iput-object p3, p0, Lr3/vb;->g:Lr3/e8;

    iput-object p4, p0, Lr3/vb;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lr3/vb;->e:Lr3/wb;

    iget-object v1, p0, Lr3/vb;->f:Lr3/ob;

    iget-object v2, p0, Lr3/vb;->g:Lr3/e8;

    iget-object v3, p0, Lr3/vb;->h:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, Lr3/wb;->b(Lr3/ob;Lr3/e8;Ljava/lang/String;)V

    return-void
.end method
