.class public final synthetic Ln6/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ln6/t;


# direct methods
.method public synthetic constructor <init>(Ln6/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/o;->e:Ln6/t;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Ln6/o;->e:Ln6/t;

    invoke-static {v0}, Ln6/t;->d(Ln6/t;)V

    return-void
.end method
