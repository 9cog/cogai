.class public final synthetic Ln6/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ln6/v;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ln6/v;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/u;->e:Ln6/v;

    iput-object p2, p0, Ln6/u;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Ln6/u;->e:Ln6/v;

    iget-object v1, p0, Ln6/u;->f:Ljava/lang/String;

    invoke-static {v0, v1}, Ln6/v$a;->a(Ln6/v;Ljava/lang/String;)V

    return-void
.end method
