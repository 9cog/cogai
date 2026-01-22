.class final Lp3/l;
.super Lp3/f;
.source "SourceFile"


# instance fields
.field private final g:Lp3/n;


# direct methods
.method constructor <init>(Lp3/n;I)V
    .locals 1

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0, p2}, Lp3/f;-><init>(II)V

    iput-object p1, p0, Lp3/l;->g:Lp3/n;

    return-void
.end method


# virtual methods
.method protected final b(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp3/l;->g:Lp3/n;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
